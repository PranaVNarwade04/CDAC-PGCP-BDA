def view_all_products(products):

    # Viewing Headers
    print(f"{"id":^5} {"name":<20} {"category":<20} {"price":>5} {"quantity":>5}")

    # Iterating through each dictionary of product in list
    for product in products:

        # Displaying in proper format
        print(f"{product["id"]} {product["name"]:<20} {product["category"]:<20} {product["price"]:>5.2f} {product["quantity"]:>5}")


products = [
    {"id": 1, "name": "Laptop", "category": "Electronics", "price": 55000, "quantity": 10},
    {"id": 2, "name": "Chair", "category": "Furniture", "price": 1500, "quantity": 50}]

view_all_products(products)

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_by_id(products):
    try:
        id_search=int(input("Enter a ID to Search: "))
    except:
        print("Enter Integer ID Only !")

    # Finding product in List
    for product in products:
        if(product["id"]==id_search):
           print(view_all_products([product["id"]]))
           return()

    raise Exception(f"Product with ID: {"id_search"} NOT FOUND in Inventory !")

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def view_single_product(products):

    item=products[0]
    print(f"id:{item["id"]}")
    print(f"name: {item["name"]}")
    print(f"category:{item["category"]}")
    print(f"price: {item["price"]}")
    print(f"quantity: {item["quantity"]}")

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------



#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def Search_by_name(products):

    name_search=input("Enter a NAME to Search: ")
    found=0 # If no product is found

    # Finding product in List
    for product in products:
        if(product["name"]==name_search): # Searching Name in dictionaries
            view_single_product([product]) 
            found+=1 # Indicating 1 Product is found

    print(f"{found} products Found...")    
    if(found):
        pass
    else:
        raise Exception(f"Product with NAME: {"name_search"} NOT FOUND in Inventory !")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise Exception("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")


    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
catalog = [
    {"id": 1, "name": "Python Programming", "author": "John Zelle","genre":"Techinical", "price": 650.00, "copies": 15},
    {"id": 2, "name": "Clean Code", "author": "Robert Martin","genre":"Techinical", "price": 950, "copies": 8},
    {"id": 3, "name": "Harry Potter", "author": "Joanne Rowling","genre":"Fictional", "price": 3100, "copies": 25}]

print(catalog)
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise Exception("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")


    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


def Search_by_Author(catalog):

    search_author=input("Ënter Author of Book to Search: ").strip().title()
    found=0
    slice_len=len(search_author)

    for book in catalog:

        if(book["author"][:slice_len]==search_author):

            View_Catalog([book])
            found+=1

    if(found):
        raise Exception(f"No Book of title:{search_author} is Found")
    else:
        print(f"{found} Records Found ! For Title:{search_author}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise Exception("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")

    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Search_by_Author(catalog)


