import matplotlib.pyplot as plt

# Marks extracted from the provided exam result document
marks = [
    18, 17, 16, 13, 13, 13, 11, 12, 16, 12, 11, 13, 15, 11, 18, 12, 16, 18, 12, 9, 
    18, 17, 16, 14, 11, 18, 0, 11, 10, 13, 16, 17, 18, 17, 17, 10, 11, 14, 13, 11, 
    8, 16, 14, 15, 15, 16, 15, 12, 15, 14, 11, 11, 13, 16, 12, 8, 16, 13, 14, 12, 
    14, 8, 13, 13, 13, 13, 17, 15, 8, 15, 11, 12, 13, 17, 11, 15, 17, 13, 13, 14, 
    0, 11, 11, 17, 18, 16, 12, 13, 0, 11, 13, 16, 15, 13, 10, 13, 11, 12, 12, 12, 0
]

# Generate student roll numbers (1 to 101)
student_numbers = list(range(1, len(marks) + 1))

# Determine dot colors: Green for Pass (>= 8), Red for Fail (< 8)
colors = ['green' if mark >= 8 else 'red' for mark in marks]

plt.figure(figsize=(12, 6))

# Create the scatter plot
plt.scatter(student_numbers, marks, c=colors, edgecolor='black', alpha=0.8, s=50)

# Add the Pass/Fail threshold line at 8 marks
plt.axhline(y=8, color='blue', linestyle='--', linewidth=1.5, label='Pass/Fail Threshold (8 Marks)')

# Set chart details
plt.title('Python and R Programming MCQ Exam-2 Result', fontsize=14, fontweight='bold')
plt.xlabel('Student Number (Sr. No.)', fontsize=12)
plt.ylabel('MCQ Marks (Out of 20)', fontsize=12)
plt.yticks(range(0, 21, 2)) 
plt.grid(axis='y', linestyle='--', alpha=0.6)

# Create custom legends for the colors
import matplotlib.patches as mpatches
pass_patch = mpatches.Patch(color='green', label='Pass (≥ 8)')
fail_patch = mpatches.Patch(color='red', label='Fail (< 8)')
threshold_line, = plt.plot([], [], color='blue', linestyle='--', label='Threshold (8)')

plt.legend(handles=[pass_patch, fail_patch, threshold_line], loc='lower right')

plt.tight_layout()
plt.show()