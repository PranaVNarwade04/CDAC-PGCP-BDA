list_dic=[{"id":1,"name":"Pranav","age":22,"marks":60},{"id":2,"name":"Hemant","age":22,"marks":76},{"id":3,"name":"Abhishek","age":32,"marks":33}]


passed_dic=[{"id":dic["id"],"marks":dic["marks"]} for dic in list_dic if(dic["marks"]>50)]

print(f"passed students: {passed_dic}")
