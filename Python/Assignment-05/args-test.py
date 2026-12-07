""" To clear the concepts of *args to solve assignment-05 exercise-01"""

# Checking syntax and working of args with len, sum and type functions
def main(*args):  
    print(f"type={type(args)}")
    print(f"len={len(args)}")
    print(f"sum={sum(args)}")

main(2,3,545,6,7,2,2)

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Checking working of args with multiple parameters
def arg_try(amount,*items,discount=0.05):
    print(f"{discount}")  # Discount would be default=0.05
    total=amount+sum(items) # Total would be 150+20+30=200
    print(f"Total={total}") # 200
    discounted_amount=total-(total*discount) # 200-(200*5/100)=190
    print(f"Amount={discounted_amount}")

arg_try(150,20,30) # 190 expected
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Checking if we can pass list in *args


def sum_plz(*args):
    add=sum(args)
    print(f"sum of List:{add}") 
    return()

sum_plz(2,4,5,6,78,9,10)

# Result we cant pass list or tuple directly instead of *args, we hve  to pass directly or
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

lis=[2,5,6,7,22,11]

def sum_plz(*args):
    add=sum(args)
    print(f"sum of List:{add}") 
    return()

sum_plz(*lis)

# Result we cant pass list or tuple directly instead of *args, we hve  to pass directly or

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------