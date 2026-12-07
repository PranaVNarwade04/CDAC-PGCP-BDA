# Starting data
prices_usd = {'milk': 4.0, 'coffee': 12.5, 'bread': 3.5, 'avocado': 6.0}

# Your code here:
price_more_five={k:v for k,v in prices_usd.items() if(v>5)}
print(price_more_five)

# Expected Output: {'coffee': 11.25, 'avocado': 5.4}

# Starting data
employees = [
    {"name": "Alice", "dept": "HR"},
    {"name": "Bob", "dept": "IT"},
    {"name": "Charlie", "dept": "HR"},
    {"name": "David", "dept": "IT"}
]

# Your code here:
# Expected Output: {'HR': ['Alice', 'Charlie'], 'IT': ['Bob', 'David']}
for dept in employees:
    dept={k,v for k,v in dept.items()}

# Starting data
scores = {
    "S01": 85,
    "S02": 35,
    "S03": 62,
    "S04": 75
}

# Your code here:
# Expected Output: {'S01': 'Distinction', 'S03': 'Pass', 'S04': 'Distinction'}
