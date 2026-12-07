global inventory
inventory= [
    {"id": 1, "item_name": "Wireless Mouse", "category": "Electronics", "unit_price": 450.0, "stock_qty": 35},
    {"id": 2, "item_name": "Ergonomic Desk", "category": "Furniture", "unit_price": 5500.0, "stock_qty": 8}]


id_counter=len(inventory)



def Register_Item(inventory):

    global id_counter

    item_name=input("Enter Item name to Add: ").strip().title()
    if(item_name.strip()==""):
        print("Name cant be Empty")
        return()
    
    item_category=input("Enter Item Category to Add: ").strip().title()
    if(item_category.strip()==""):
        print("Category cant be Empty")
        return()

    item_price=input("Enter Item Price to Add: ")
    if(item_price==""):
        print("Price cant be Empty")

    item_price=float(item_price)
    if(item_price>=0):
        raise Exception("Price Must be Positive Only!")

    item_quantity=input("Enter Item Quantity to Add: ")
    if(item_price.strip()==""):
        print("Price cant be Empty")

    item_quantity=int(item_quantity)
    if(item_quantity>0):
        raise Exception("Stock Quantity cant be Negitive!")


    item_id=id_counter+1
    id_counter=id_counter+1
    item={"id":item_id,"name":item_name,"category":item_category,"unit_price":item_price,"stock_qty":item_quantity}
    inventory.append(item)

    print(f"Item: {item_name} with id:{item_id} is Added Successfully !")
    return()

Register_Item(inventory)