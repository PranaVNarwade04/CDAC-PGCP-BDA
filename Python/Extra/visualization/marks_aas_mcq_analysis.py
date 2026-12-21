import matplotlib.pyplot as plt
import matplotlib.patches as mpatches
import numpy as np

# Marks (out of 20) extracted from Advanced Analytics and Statistics MCQ Result (17-12-2026)
marks = [
    19, 19, 20, 8, 10, 14, 17, 14, 19, 15, 11, 12, 14, 11, 17, 12, 15, 12, 15, 13,
    15, 12, 14, 13, 11, 13, 0, 14, 14, 12, 13, 7, 13, 16, 13, 10, 0, 14, 10, 10,
    6, 11, 16, 14, 14, 13, 13, 14, 14, 12, 11, 18, 19, 17, 12, 0, 17, 20, 13, 10,
    12, 11, 11, 11, 8, 11, 13, 10, 15, 11, 11, 10, 8, 17, 13, 14, 13, 14, 10, 14,
    11, 12, 16, 10, 14, 13, 10, 6, 0, 13, 17, 17, 11, 17, 16, 11, 12, 15, 13, 13, 13
]

sr_nos = list(range(1, len(marks) + 1))
overall_avg = np.mean(marks)
present_avg = np.mean([m for m in marks if m > 0])
pass_threshold = 8

# Color: Green for Pass (>= 8), Red for Fail/Absent (< 8)
colors = ['mediumseagreen' if m >= pass_threshold else 'red' for m in marks]

plt.figure(figsize=(14, 7))

# Scatter plot for all students
plt.scatter(sr_nos, marks, c=colors, edgecolor='black', alpha=0.8, s=60)

# Highlight your score (Sr. No. 57)
your_sr, your_mark = 57, marks[56]
plt.scatter(your_sr, your_mark, c='gold', marker='*', edgecolor='black', s=420, zorder=5,
            label=f'You (Sr. {your_sr}: {your_mark}/20 | Rank 8)')
plt.annotate(f'You (Sr. 57)\n{your_mark}/20 (Rank 8)',
             xy=(your_sr, your_mark),
             xytext=(your_sr + 4, your_mark + 1.8),
             arrowprops=dict(facecolor='black', shrink=0.05, width=1.5, headwidth=6),
             fontsize=10, fontweight='bold',
             bbox=dict(boxstyle="round,pad=0.3", fc="gold", alpha=0.85))

# Reference lines
plt.axhline(y=overall_avg, color='purple', linestyle='--', linewidth=1.5,
            label=f'Class Avg - All ({overall_avg:.2f}/20)')
plt.axhline(y=present_avg, color='dodgerblue', linestyle='-.', linewidth=1.3,
            label=f'Class Avg - Present ({present_avg:.2f}/20)')
plt.axhline(y=pass_threshold, color='red', linestyle=':', linewidth=1.5,
            label=f'Pass Threshold ({pass_threshold}/20)')

# Formatting
plt.title('Advanced Analytics & Statistics MCQ Result (17-12-2026)', fontsize=15, fontweight='bold')
plt.xlabel('Serial Number (Sr. No.)', fontsize=12)
plt.ylabel('MCQ Marks (Out of 20)', fontsize=12)
plt.ylim(-1, 22)
plt.yticks(range(0, 21, 2))
plt.xticks(range(0, 105, 5))
plt.grid(True, linestyle='--', alpha=0.35)

# Legend
pass_patch = mpatches.Patch(color='mediumseagreen', label='Pass (≥ 8)')
fail_patch = mpatches.Patch(color='red', label='Fail / Absent (< 8)')
handles, _ = plt.gca().get_legend_handles_labels()
handles.extend([pass_patch, fail_patch])
plt.legend(handles=handles, loc='lower right', framealpha=0.92, ncol=2)

plt.tight_layout()
plt.show()