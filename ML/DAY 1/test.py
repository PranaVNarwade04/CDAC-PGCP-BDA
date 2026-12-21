# Revision of Day 1

sum="Bruh"

a=4
b=3

print(a,b)

# print(sum(a,b)) # String is not callable ERORR


#----------------------------------------------------------------------------------------------------------
# Benchmarking

import time
nums=list(range(1,9999))

print("Iterative way")
start=time.time()
for i in nums:
	i=i**2

end=time.time()
print(end-start)

#----------------------------------------------------------------------------------------------------------

nums=list(range(1,9999))
print("Comprehension Way")
start=time.time()
[i**2 for i in nums]

end=time.time()
print(end-start)

#----------------------------------------------------------------------------------------------------------

nums=list(range(1,9999))
print("Using Functions")
start=time.time()
map(lambda x:x**2,nums)

end=time.time()
print(end-start)

#----------------------------------------------------------------------------------------------------------

# Deep Profiling

def fun1(nums):
	for i in nums:
		i=i+1
	

import cProfile
cProfile.run("fun1(nums)")

#----------------------------------------------------------------------------------------------------------



