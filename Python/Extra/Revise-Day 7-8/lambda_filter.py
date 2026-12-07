even=[]
nums=[1,2,54,54,645,65,65,4,3,454,4,34343,46,465,4]

def Interate(nums):
    for num in nums:
        if(num%2==0):
            even.append(num)
    return(even)

print(f"For Loop ans: {Interate(nums)}")


def Comprehension(nums):
    even=[n for n in nums if(n%2==0)]
    return(even)

print(f"For Comprehension ans: {Comprehension(nums)}")

# List Comphression with lambda function
even_func=lambda even:[n for n in nums if(n%2==0)] # Filtering in comprehension
print(f"For Lambda ans: {even_func(nums)}")

list_odd=[]
is_odd=lambda x: x%2!=0
for n in nums:
    if(is_odd(n)):
        list_odd.append(n)
    else:
        pass

print(f"Using for loop and lambda: odd list: {list_odd}")



# even=filter(Interate,[nums])
# print(f"Ans Using Filter: {even}")

EVEN=list(filter(lambda x: x%2==0 ,nums))
print(f"For filter ans: {EVEN}")