import matplotlib.pyplot as plt

# Total marks (out of 60) extracted from the Python Lab Exam Result document
marks = [
    56, 58, 18, 50, 50, 56, 50, 54, 56, 53, 53, 56, 56, 51, 58, 56, 53, 58, 55, 52,
    58, 57, 57, 56, 54, 59, 0, 53, 50, 55, 53, 55, 58, 57, 55, 50, 53, 53, 56, 52,
    50, 54, 53, 56, 56, 56, 57, 50, 57, 54, 54, 51, 54, 58, 53, 53, 58, 48, 54, 55,
    54, 48, 56, 55, 55, 52, 59, 58, 53, 57, 53, 53, 56, 59, 53, 57, 58, 55, 54, 54,
    51, 55, 54, 56, 59, 57, 56, 56, 50, 54, 57, 57, 58, 53, 52, 57, 56, 54, 54, 54, 53
]

# Generate student roll numbers (1 to 101)
student_numbers = list(range(1, len(marks) + 1))

# Pass threshold for a 60-mark exam is typically 24 (40%)
# Based on the document, 18 is a Fail (F) and 48 is a Pass (P)
threshold = 24 

# Determine colors and sizes for the scatter plot
colors = []
sizes = []

for idx, mark in enumerate(marks):
    roll_no = idx + 1
    
    # Highlight your specific roll number (57)
    if roll_no == 57:
        colors.append('gold')
        sizes.append(250) # Make your dot much larger
    else:
        colors.append('green' if mark >= threshold else 'red')
        sizes.append(60)  # Standard dot size

plt.figure(figsize=(14, 7))

# Create the main scatter plot
plt.scatter(student_numbers, marks, c=colors, edgecolor='black', alpha=0.8, s=sizes)

# Highlight Roll No 57 with a star marker overlaid on top
your_roll = 57
your_mark = marks[your_roll - 1]
plt.scatter(your_roll, your_mark, c='gold', marker='*', edgecolor='black', s=400, label=f'You (Roll {your_roll}: {your_mark} Marks)')

# Add an annotation text pointing to your dot
plt.annotate(f'Roll 57\n{your_mark}/60', 
             xy=(your_roll, your_mark), 
             xytext=(your_roll - 5, your_mark - 10),
             arrowprops=dict(facecolor='black', shrink=0.05, width=1.5, headwidth=6),
             fontsize=10, fontweight='bold', bbox=dict(boxstyle="round,pad=0.3", fc="gold", alpha=0.5))

# Add the Pass/Fail threshold line
plt.axhline(y=threshold, color='blue', linestyle='--', linewidth=1.5, label=f'Pass Threshold ({threshold} Marks)')

# Set chart details
plt.title('Python Lab Exam Result (Total/60)', fontsize=16, fontweight='bold')
plt.xlabel('Student Number (Sr. No.)', fontsize=12)
plt.ylabel('Total Marks (Out of 60)', fontsize=12)
plt.yticks(range(0, 65, 5)) 
plt.xticks(range(0, 105, 5))
plt.grid(axis='both', linestyle='--', alpha=0.4)

# Create custom legends
import matplotlib.patches as mpatches
pass_patch = mpatches.Patch(color='green', label=f'Pass (≥ {threshold})')
fail_patch = mpatches.Patch(color='red', label=f'Fail/Absent (< {threshold})')

# Combine handles for legend
handles, labels = plt.gca().get_legend_handles_labels()
handles.extend([pass_patch, fail_patch])
plt.legend(handles=handles, loc='lower right', framealpha=0.9)

plt.tight_layout()
plt.show()