import subprocess
import os
from datetime import datetime

# Project details
project_name = "E-Commerce"

# ✅ Function to get unique authors from Git commits
def get_git_authors(repo_path):
    os.chdir(repo_path)
    result = subprocess.run(
        ['git', 'log', '--pretty=format:%an', '--no-merges'],
        stdout=subprocess.PIPE, text=True
    )
    authors = set(result.stdout.strip().split("\n"))  # Remove duplicates
    return list(authors)

# ✅ Function to get Git changes per author
def get_git_changes(repo_path, author, since, file_extensions):
    os.chdir(repo_path)
    command = [
        'git', 'log', '--no-merges', f'--since={since}', '--author={}'.format(author),
        '--pretty=tformat:', '--numstat'
    ]
    
    result = subprocess.run(command, stdout=subprocess.PIPE, text=True)
    output = result.stdout
    
    added_lines = 0
    removed_lines = 0
    
    for line in output.splitlines():
        parts = line.split()
        if len(parts) == 3:
            added, removed, filename = parts
            if any(filename.endswith(ext) for ext in file_extensions):
                added = int(added) if added.isdigit() else 0
                removed = int(removed) if removed.isdigit() else 0
                added_lines += added
                removed_lines += removed

    net_new_lines = added_lines - removed_lines
    return added_lines, removed_lines, net_new_lines

# ✅ Get repository path
repo_path = os.getenv('WORKSPACE', os.getcwd())  # Default to current directory

# ✅ Get authors automatically from Git
authors = get_git_authors(repo_path)

# ✅ Define file extensions per project type (Java & Angular)
file_extensions = {
    "java": [".java"],
    "angular": [".ts", ".html", ".css"]
}

# ✅ Start HTML report
html_report = f"""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>{project_name} - Developer Productivity Report</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {{ font-family: Arial, sans-serif; margin: 20px; }}
        h2 {{ color: #5a5a5a; text-align: center; }}
        table {{ width: 100%; border-collapse: collapse; margin-top: 20px; }}
        th, td {{ border: 1px solid #ddd; padding: 10px; text-align: center; }}
        th {{ background-color: #B284BE; color: white; }}
        tr:nth-child(even) {{ background-color: #f9f9f9; }}
        .highlight {{ font-weight: bold; color: #333; }}
    </style>
</head>
<body>
    <h2>{project_name} - Developer Productivity Report</h2>
    <p><strong>Generated on:</strong> {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}</p>
    <table>
        <tr>
            <th>Author</th>
            <th>Period</th>
            <th>Added Lines</th>
            <th>Removed Lines</th>
            <th>Net New Lines</th>
        </tr>
"""

# ✅ Generate data for each developer
for author in authors:
    added_day, removed_day, net_day = get_git_changes(repo_path, author, "3 days ago", file_extensions["java"] + file_extensions["angular"])
    added_week, removed_week, net_week = get_git_changes(repo_path, author, "7 days ago", file_extensions["java"] + file_extensions["angular"])
    added_month, removed_month, net_month = get_git_changes(repo_path, author, "15 days ago", file_extensions["java"] + file_extensions["angular"])

    html_report += f"""
        <tr><td rowspan="3" class="highlight">{author}</td><td>Last 3 Days</td><td>{added_day}</td><td>{removed_day}</td><td>{net_day}</td></tr>
        <tr><td>Last 7 Days</td><td>{added_week}</td><td>{removed_week}</td><td>{net_week}</td></tr>
        <tr><td>Last 15 Days</td><td>{added_month}</td><td>{removed_month}</td><td>{net_month}</td></tr>
    """

# ✅ Close the HTML file
html_report += """
    </table>
</body>
</html>
"""

# ✅ Save the report
output_file = f"{project_name}-Git-Report.html"
with open(output_file, "w", encoding="utf-8") as file:
    file.write(html_report)

print(f"✔ Report generated: {output_file}".encode("utf-8", errors="ignore").decode("utf-8"))

