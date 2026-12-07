"""Ïnventory Management System"""

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
global inventory
inventory= [
    {"id": 1, "item_name": "Wireless Mouse", "category": "Electronics", "unit_price": 450.0, "stock_qty": 35},
    {"id": 2, "item_name": "Ergonomic Desk", "category": "Furniture", "unit_price": 5500.0, "stock_qty": 8}]


id_counter=len(inventory)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

class EmptyInventoryError(Exception):
    pass

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def line():
    print("-"*80)
    return()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def yes_no():
    y_n=input("Are your sure about this Action y/n[NO]: ")
    if(y_n.strip()==""):
        return False
    if(y_n.strip().lower()[0]!="y"):
        return(False)
    else:
        return(True)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Total_stock_value_per_item(unit_price,stock_qty):
    Total_Stock_Value_per_item = unit_price * stock_qty
    return(Total_Stock_Value_per_item)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Register_Item(inventory):

    global id_counter

    try:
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
        if(item_price<=0):
            print("Price Must be Positive Only!")
            return()

        item_quantity=input("Enter Item Quantity to Add: ")
        if(item_quantity.strip()==""):
            print("Price cant be Empty")

        item_quantity=int(item_quantity)
        if(item_quantity<0):
            print("Stock Quantity cant be Negitive!")
            return()


    except:
        print("Price and Unit Price must be Float and Integer Respectively!")
        return()

    item_id=id_counter+1
    id_counter=id_counter+1
    item={"id":item_id,"name":item_name,"category":item_category,"unit_price":item_price,"stock_qty":item_quantity}
    inventory.append(item)

    print(f"Item: {item_name} with id:{item_id} is Added Successfully !")
    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def show_one_product():

    if(not inventory):
        raise EmptyInventoryError("Inventory is Empty! Add before Viewing ")

    item=inventory[0]
    item_id,name,catergory,price,quantity=item.values()
    total_value=Total_stock_value_per_item(price,quantity)

    if(quantity<10):
        print(f"Quantity of name: {item[name]} is Less than 10")

    line()
    print(f"id                    : {item[item_id]}")
    print(f"name                  : {item[name]}")
    print(f"Category              : {item[catergory]}")
    print(f"Price                 : {item[price]}")
    print(f"Unit Quantity         : {item[quantity]}")
    print(f"Total Value           : {item[total_value]}")
    line()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Inventory_Directory():

    if(not inventory):
        raise EmptyInventoryError("Inventory is Empty! Add before Viewing ")

    if(len(inventory)==1):
        show_one_product()

    line()
    print(f"{"ID":^5} {"Name":<25} {"Category":<25} {"Price":^10} {"Quantity":^5} {"Total Value":^10}")
    line()
    
    for item in inventory:
        item_id,name,catergory,price,quantity=item.values()
        total_value=Total_stock_value_per_item(price,quantity)
        if(quantity<10):
            print(f"Quantity of {name} with id:{item_id} is Less than 10!")

        print(f"{item_id:^5} {name:<25} {catergory:<25} {price:^10} {quantity:^5} {total_value:^10}")
        line()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def search_by_id():

    item_id=input("Enter Item Quantity to Add: ")
    if(item_quantity.strip()==""):
        print("Price cant be Empty")


#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_Inventory():

    print("Actions Avialable: ")
    display_search_menu="""
    | [1] Register Item 
    | [2] Inventory Directory 
    | [3] Search Inventory 
    """

    line()
    print(display_search_menu)
    line()

    try:
        choice=int(input("Enter your choice to perform actions: "))

    except Exception as err:
        print(f" Choice Must be Integer Only {err}")

    match(choice):
        case(1):
            pass

        case(2):
            pass

        case(3):
            pass

        case _:
            raise Exception("Choice Must be 1-3 Only!")
    
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def main():

    while(True):
        try:
            choice=menu()
            match(choice):

                case(1):
                    Register_Item(inventory)

                case(2):
                    Inventory_Directory()

                case(3):
                    Search_Inventory()

                case(4):
                    pass

                case(5):
                    pass

                case(6):
                    pass

                case(7):
                    pass

                case(8):
                    if(yes_no()):
                        print("Exiting...!")
                        line()
                        return()

                case _:
                    raise Exception("The Choice should be from 1-8 only!")

        except Exception as epp:
            print(f"System Says: {epp}")                


#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def menu():

    print("Actions Avialable: ")
    display_menu="""
    | [1] Register Item 
    | [2] Inventory Directory 
    | [3] Search Inventory 
    | [4] Restock / Update Item 
    | [5] Purge Item 
    | [6] Save to Flat-File 
    | [7] Load from Flat-File
    | [8]Terminate
    """

    line()
    print(display_menu)
    line()

    try:
        choice=int(input("Enter your choice to perform actions: "))

    except Exception as err:
        print(f" Choice Must be Integer Only {err}")

    return(choice)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

if __name__== "__main__":
    main()



#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
