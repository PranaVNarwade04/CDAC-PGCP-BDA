n,space,k=input() # Taking Input
ele=input() # Taking Array input
k=int(k)
n=int(n)

num=ele.split() # making stream into list

soln=num[k:]+num[:k] # slicing and rearranging into new list
for i in soln:
    print(i,end=" ") # converting back to stream format
