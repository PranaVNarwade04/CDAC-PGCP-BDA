"""

Given an integer array nums and an integer k, 
return true if there are two distinct indices
 i and j in the array such that nums[i] == nums[j] 
 and abs(i - j) <= k.

Example 1:

Input: nums = [1,2,3,1], k = 3
Output: true
Example 2:

Input: nums = [1,0,1,1], k = 1
Output: true
Example 3:

Input: nums = [1,2,3,1,2,3], k = 2
Output: false
 """

# def containsNearbyDuplicate(lis,k):
#     dic={}
#     min_dist=lis[0]
#     for i in range(len(lis)):
#         if(lis[i] not in dic.keys()):
#             dic[lis[i]]=i
#         else:
#             diff=abs(i-dic[lis[i]])
#             if(diff<min_dist):
#                 min_dist=diff
#             dic[lis[i]]=1
#     if(min_dist>k):
#         return False
#     else:
#         return True

def containsNearbyDuplicate(lis, k):
    dic = {}
    for i in range(len(lis)):
        if lis[i] in dic and i - dic[lis[i]] <= k:
            return True
        # Always update to the most recent index
        dic[lis[i]] = i
    return False

print(containsNearbyDuplicate([1, 2, 3, 1, 2, 3], 1))  # Output: False

        


