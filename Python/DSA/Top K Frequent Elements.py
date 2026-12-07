def topKFrequent(nums: list[int], k: int) -> list[int]:
    dic={}
    for num in nums:
        if(num in dic.keys()):
            dic[num]+=1
        else:
            dic[num]=1
    max_k_count=(sorted(dic.values(),reverse=True)[:k])

    top_k_count={num:dic[num] for num in dic.keys() if(dic[num] in max_k_count)}
    return(top_k_count)

topKFrequent([1,1,1,2,2,3,3,3], 2)