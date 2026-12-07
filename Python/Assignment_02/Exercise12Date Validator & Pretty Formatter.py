"""Your program must:
1. Verify if the date is valid. To be valid:
The month must be between 1 and 12 inclusive.
The day must be valid for that specific month (e.g., April, June, September, November have 30 days; others have 31 days).
For February, the day must be at most 29 in a leap year (divisible by 4, except for centuries not divisible by 400) and at most 28 in standard years.

2. If the date is valid, use a tuple of month names 
("January", "February", ...) to format and

print the date in a long-form readable layout: 
"MonthName DD, YYYY"
.
3. If the date is invalid, print 
"Invalid Date"
.
Sample Input: 
"26/08/2026"
Sample Output: 
"August 26, 2026"
Sample Input: 
"29/02/2026"
 (2026 is not a leap year)
Sample Output: 
"Invalid Date"
Sample Input: 
"31/04/2026"
 (April only has 30 days)
Sample Output: 
"Invalid Date"""

def valid_date(dd,mm,yyyy):
    # Finding yyyy is b

    return()


def main():

    # Taking Input
    date=input("Enter a date:")

    # Looping untill two / are present
    while(True):
        try:
            # Unpacking Date/Month/Year
            dd,mm,yyyy=date.split("/")

        except:
            print("Wrong Input!")
            try_again=input("Wanna Try Again?y/n: ")
            if(try_again.strip().lower()=="y"):
                date=input("Enter a date:")
            else:
                print("...Exiting...")
                return()
        else:

            break

    # Looping untill the input are integer only int/int/int
    while(True):
        try:
            dd=int(dd)
            mm=int(mm)
            yyyy=int(yyyy)
            
        

        except Exception as err:
            print("Wrong Input!")
            print("Python says:",err)
            try_again=input("Wanna Try Again?y/n: ")
            if(try_again.strip().lower()=="y"):
                date=input("Enter a date:")
                dd,mm,yyyy=date.split("/")
            else:
                print("...Exiting...")
                return()
        else:
            break
    print("All Int moving to next func...")  
    valid_date(dd,mm,yyyy)

    return()

main()
        
