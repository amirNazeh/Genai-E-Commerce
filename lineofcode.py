project_name="E-Commerce"
def get_git_changes(repo_path, author, since, file_extensions):
    os.chdir(repo_path)
    command = [
        'git', 'log', f'--since="{since}"', '--author={}'.format(author),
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
            # Check if file extension matches any of the extensions for the current author
            if any(filename.endswith(ext) for ext in file_extensions):
                added = int(added) if added.isdigit() else 0
                removed = int(removed) if removed.isdigit() else 0
                added_lines += added
                removed_lines += removed
    net_new_lines = added_lines - removed_lines
    return added_lines, removed_lines, net_new_lines


authors = [
    "abdullah_ezzat",
    "ali abdelsalam",
    "amirNazeh",
    "ebrahim5599", 
    "3atofa"   
]

author_files = {
    "abdullah_ezzat": [".java"],
    "ali abdelsalam": [".java"],
    "amirNazeh": [".ts", ".html", ".css"],
    "ebrahim5599": [".java"],
    "3atofa" : [".ts", ".html", ".css"]
}

import subprocess
import os
import openpyxl
from openpyxl import Workbook
from openpyxl.styles import Font, Color, Alignment, Border, Side, PatternFill


repo_path = os.getenv('WORKSPACE', '')
wb = Workbook()
ws = wb.active

header_font = Font(bold=True, color="FFFFFF")
purple_fill = PatternFill(start_color="B284BE", end_color="B284BE", fill_type="solid")
orange_fill = PatternFill(start_color="FFA500", end_color="FFA500", fill_type="solid")
general_fill = PatternFill(start_color="FFF0F5", end_color="FFF0F5", fill_type="solid")
center_aligned_text = Alignment(horizontal="center")
border = Border(left=Side(style='thin'), right=Side(style='thin'), top=Side(style='thin'), bottom=Side(style='thin'))

# Adjust column dimensions for additional column
ws.column_dimensions['A'].width = 20
ws.column_dimensions['B'].width = 20
ws.column_dimensions['C'].width = 20
ws.column_dimensions['D'].width = 20
ws.column_dimensions['E'].width = 20  

# Modify headers for additional column
ws.merge_cells('A1:A2')
ws.merge_cells('B1:B2')
ws.merge_cells('C1:E1')  # Adjust to span new column
ws['A1'] = "Author"
ws['B1'] = "Period"
ws['C1'] = project_name
ws['C2'] = "Added Lines"
ws['D2'] = "Removed Lines"
ws['E2'] = "Net New Lines"  # New header

for col in ['A', 'B', 'C', 'D', 'E']:  # Include new column
    ws[f'{col}1'].font = header_font
    ws[f'{col}1'].fill = purple_fill
    ws[f'{col}1'].alignment = center_aligned_text
    ws[f'{col}2'].font = header_font
    ws[f'{col}2'].fill = orange_fill
    ws[f'{col}2'].alignment = center_aligned_text
    ws[f'{col}1'].border = ws[f'{col}2'].border = border
start_row = 3
for author in authors:
    file_exts = author_files.get(author, [])
    added_day, removed_day, net_day = get_git_changes(repo_path, author, "3 day ago", file_exts)
    added_week, removed_week, net_week = get_git_changes(repo_path, author, "10 days ago", file_exts)
    added_month, removed_month, net_month = get_git_changes(repo_path, author, "20 days ago", file_exts)
    
    ws.merge_cells(f'A{start_row}:A{start_row+2}')
    ws[f'A{start_row}'] = author
    ws[f'A{start_row}'].alignment = center_aligned_text
    ws[f'A{start_row}'].fill = general_fill
    ws[f'B{start_row}'] = "Last 3 Day"
    ws[f'C{start_row}'] = added_day
    ws[f'D{start_row}'] = removed_day
    ws[f'E{start_row}'] = net_day
    ws[f'B{start_row+1}'] = "Last 10 days"
    ws[f'C{start_row+1}'] = added_week
    ws[f'D{start_row+1}'] = removed_week
    ws[f'E{start_row+1}'] = net_week
    ws[f'B{start_row+2}'] = "Last 20 days"
    ws[f'C{start_row+2}'] = added_month
    ws[f'D{start_row+2}'] = removed_month
    ws[f'E{start_row+2}'] = net_month
    start_row += 3

wb.save(project_name+"-New-line-of-code.xlsx")
