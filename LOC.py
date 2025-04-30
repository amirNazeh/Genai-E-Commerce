import subprocess
import os
import json
from datetime import datetime

# Your project repositories (edit these paths)
REPO_PATHS = {
    "E-Commerce": "https://github.com/GenAI-GmbH-Projects/E-Commerce.git",
    "Classical-Travel": "https://github.com/GenAI-GmbH-Projects/Classical-Travel.git"
}

file_extensions = [".java", ".ts", ".html", ".css"]

def get_git_authors(repo_path):
    if not os.path.exists(os.path.join(repo_path, ".git")):
        print(f"❌ Skipping: {repo_path} is not a valid Git repo")
        return []
    os.chdir(repo_path)
    result = subprocess.run(
        ['git', 'log', '--pretty=format:%an', '--no-merges'],
        stdout=subprocess.PIPE, text=True
    )
    authors = set(result.stdout.strip().split("\n")) if result.stdout else set()
    return list(authors)

def get_git_changes(repo_path, author, since):
    if not os.path.exists(os.path.join(repo_path, ".git")):
        return 0, 0, 0
    os.chdir(repo_path)
    command = [
        'git', 'log', '--no-merges', f'--since={since}', '--author={}'.format(author),
        '--pretty=tformat:', '--numstat'
    ]
    result = subprocess.run(command, stdout=subprocess.PIPE, text=True)
    output = result.stdout if result.stdout else ""
    added, removed = 0, 0
    for line in output.splitlines():
        parts = line.split()
        if len(parts) == 3:
            a, r, f = parts
            if any(f.endswith(ext) for ext in file_extensions):
                a = int(a) if a.isdigit() else 0
                r = int(r) if r.isdigit() else 0
                added += a
                removed += r
    return added, removed, added - removed

# Final output dict
multi_repo_data = {
    "generated_on": datetime.now().strftime('%Y-%m-%d %H:%M:%S'),
    "projects": {}
}

# Loop through each repo
for name, path in REPO_PATHS.items():
    print(f"\n🔍 Processing repo: {name}")
    authors = get_git_authors(path)
    repo_data = {"authors": {}}
    for author in authors:
        stats = {}
        for label, since in [("last_3_days", "3 days ago"), ("last_7_days", "7 days ago"), ("last_15_days", "15 days ago")]:
            a, r, n = get_git_changes(path, author, since)
            stats[label] = {"added": a, "removed": r, "net": n}
        repo_data["authors"][author] = stats
    multi_repo_data["projects"][name] = repo_data

# Save combined output
with open("MultiRepo_Git_Report.json", "w", encoding="utf-8") as f:
    json.dump(multi_repo_data, f, indent=4)

print("✅ Multi-repo JSON report saved: MultiRepo_Git_Report.json")
