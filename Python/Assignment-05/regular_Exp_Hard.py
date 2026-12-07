"""
Level 3: Hard — API Gateway Log & Transaction Extractor

Write a function extract_api_logs(log_data) that parses a multi-line text log 
from an API gateway and extracts valid requests into a structured list of dictionaries.

Rules:
------
1. Target Lines:
   Extract lines representing HTTP client requests following this general structure:
   [2026-09-06 14:30:00] INFO GET /api/v2/users?role=admin - 200 OK

2. Named Capture Groups:
   Your compiled regular expression must use named capture groups ((?P<name>...)) 
   to extract four specific fields from matching lines:
   - timestamp: The date and time inside the square brackets.
   - method   : The HTTP verb (GET, POST, PUT, or DELETE).
   - endpoint : The route path and optional query parameters.
   - status   : The 3-digit numeric HTTP status code.

3. Filtering & Ignored Lines:
   Ignore lines starting with DB_QUERY or lines that do not match the standard HTTP log structure.

4. Output:
   Return a list of dictionaries containing the captured fields, with status converted to an integer.

Example Input:
--------------
raw_logs = \"\"\"
[2026-09-06 10:15:30] INFO GET /v1/products - 200 OK
DB_QUERY SELECT * FROM users WHERE id = 5;
[2026-09-06 10:16:00] ERROR POST /v1/checkout?id=99 - 500 Internal Error
Corrupted log entry here without format
[2026-09-06 10:17:15] INFO DELETE /v1/item/42 - 204 No Content
\"\"\"

Example Output:
---------------
[
    {"timestamp": "2026-09-06 10:15:30", "method": "GET", "endpoint": "/v1/products", "status": 200},
    {"timestamp": "2026-09-06 10:16:00", "method": "POST", "endpoint": "/v1/checkout?id=99", "status": 500},
    {"timestamp": "2026-09-06 10:17:15", "method": "DELETE", "endpoint": "/v1/item/42", "status": 204}
]
"""
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Creating function to display Line
def line():
    print("_"*80)
    return()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
import re

raw_logs = """
[2026-09-06 10:15:30] INFO GET /v1/products - 200 OK
DB_QUERY SELECT * FROM users WHERE id = 5;
[2026-09-06 10:16:00] ERROR POST /v1/checkout?id=99 - 500 Internal Error
Corrupted log entry here without format
[2026-09-06 10:17:15] INFO DELETE /v1/item/42 - 204 No Content
"""
line()
timestamp_pattern=r"(\[\d{4}-\d{2}-\d{2} \d{2}:\d{2}:\d{2}\])"
timestamp=re.findall(timestamp_pattern,raw_logs)
print(f"{timestamp=}")
line()

status_pattern=r"- (\d{3})"
status=re.findall(status_pattern,raw_logs)
print(f"{status=}")
line()

method_pattern=method_pattern = r"\b(GET|POST|PUT|DELETE)\b"
method=re.findall(method_pattern,raw_logs)
print(f"{method=}")
line()

endpoint_pattern = r"(/\S+)"
endpoint = re.findall(endpoint_pattern, raw_logs)
print(f"{endpoint=}")
line()

for i in range(3):
    dic=
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

