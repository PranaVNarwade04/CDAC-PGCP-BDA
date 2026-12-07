import matplotlib.pyplot as plt
import pandas as pd

# Raw data from your results list
data = [
    (1, 8, 'P'), (2, 6, 'F'), (3, 11, 'P'), (4, 6, 'F'), (5, 8, 'P'), (6, 8, 'P'), (7, 11, 'P'), (8, 8, 'P'), (9, 5, 'F'), (10, 9, 'P'),
    (11, 9, 'P'), (12, 7, 'F'), (13, 11, 'P'), (14, 7, 'F'), (15, 7, 'F'), (16, 6, 'F'), (17, 8, 'P'), (18, 8, 'P'), (19, 4, 'F'), (20, 7, 'F'),
    (21, 9, 'P'), (22, 11, 'P'), (23, 6, 'F'), (24, 5, 'F'), (25, 7, 'F'), (26, 10, 'P'), (27, 0, 'A'), (28, 8, 'P'), (29, 7, 'F'), (30, 10, 'P'),
    (31, 7, 'F'), (32, 3, 'F'), (33, 11, 'P'), (34, 9, 'P'), (35, 7, 'F'), (36, 7, 'F'), (37, 6, 'F'), (38, 7, 'F'), (39, 8, 'P'), (40, 6, 'F'),
    (41, 7, 'F'), (42, 6, 'F'), (43, 8, 'P'), (44, 6, 'F'), (45, 8, 'P'), (46, 9, 'P'), (47, 11, 'P'), (48, 5, 'F'), (49, 7, 'F'), (50, 7, 'F'),
    (51, 8, 'P'), (52, 10, 'P'), (53, 11, 'P'), (54, 11, 'P'), (55, 11, 'P'), (56, 4, 'F'), (57, 10, 'P'), (58, 7, 'F'), (59, 8, 'P'), (60, 9, 'P'),
    (61, 9, 'P'), (62, 4, 'F'), (63, 5, 'F'), (64, 11, 'P'), (65, 8, 'P'), (66, 7, 'F'), (67, 9, 'P'), (68, 8, 'P'), (69, 5, 'F'), (70, 5, 'F'),
    (71, 6, 'F'), (72, 6, 'F'), (73, 16, 'P'), (74, 9, 'P'), (75, 3, 'F'), (76, 9, 'P'), (77, 8, 'P'), (78, 10, 'P'), (79, 9, 'P'), (80, 7, 'F'),
    (81, 5, 'F'), (82, 9, 'P'), (83, 8, 'P'), (84, 10, 'P'), (85, 7, 'F'), (86, 7, 'F'), (87, 9, 'P'), (88, 9, 'P'), (89, 5, 'F'), (90, 6, 'F'),
    (91, 12, 'P'), (92, 9, 'P'), (93, 7, 'F'), (94, 5, 'F'), (95, 7, 'F'), (96, 9, 'P'), (97, 8, 'P'), (98, 6, 'F'), (99, 5, 'F'), (100, 8, 'P'),
    (101, 10, 'P')
]

df = pd.DataFrame(data, columns=['RollNo', 'Marks', 'Status'])

# Map colors: Green for Pass, Red for Fail, Gray for Absent
color_map = {'P': '#2ca02c', 'F': '#d62728', 'A': '#7f7f7f'}
colors = df['Status'].map(color_map)

plt.figure(figsize=(12, 6))

# Plot the scatter graph
plt.scatter(df['RollNo'], df['Marks'], c=colors, s=50, alpha=0.7, edgecolors='black')

# Highlight your specific score
pranav = df[df['RollNo'] == 57]
plt.scatter(pranav['RollNo'], pranav['Marks'], color='gold', s=300, marker='*', edgecolors='black', label="You (Pranav)")

# Add a horizontal line for the passing cutoff
plt.axhline(y=8, color='black', linestyle='--', alpha=0.5, label='Passing Cutoff (8)')

plt.title('Python MCQ Exam Results Scatter Plot (Aug 2026 Batch)', fontsize=14, fontweight='bold', pad=15)
plt.xlabel('Student Roll Number', fontsize=12)
plt.ylabel('Marks Scored (out of 20)', fontsize=12)
plt.yticks(range(0, 21, 2))
plt.grid(axis='y', linestyle='--', alpha=0.6)
plt.legend()

plt.tight_layout()
plt.show()