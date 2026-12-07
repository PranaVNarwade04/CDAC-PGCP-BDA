def process_dataset(dataset,new_list):

    for i in dataset:
        a,b,c=i
        new_list.append(a)
        new_list.append(b)
        new_list.append(c)
    print(new_list)
    return(new_list)
        


dataset=[("Laptop", "Price: 1200", "Rating: 4.8"), ("Phone", "Price: 800", "Rating: 4.5")]
new_list=[]
process_dataset(dataset,new_list)

