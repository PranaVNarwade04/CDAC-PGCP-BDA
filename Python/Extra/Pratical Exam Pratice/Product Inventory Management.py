"""
Product Inventory Management System

Objective:
In this lab examination, you are required to develop a basic Python application using fundamental programming concepts.
This task evaluates your ability to:
● Use variables, conditions, and loops
● Work with lists and dictionaries
● Implement simple functions
● Perform basic CRUD operations
● Handle simple input validation

Problem Statement:
Develop a “Product Inventory Management System” using Python.
The application should allow users to:
● Add products
● View all products
● Search products
● Update products
● Delete products

Data Storage (Important Change):
● Data must be stored in a list of dictionaries
● Each product is represented as a dictionary

Example Structure:
products = [
    {"id": 1, "name": "Laptop", "category": "Electronics", "price": 55000, "quantity": 10},
    {"id": 2, "name": "Chair", "category": "Furniture", "price": 1500, "quantity": 50}
]

Product Fields:
Each product must contain:
● id (auto-generated integer)
● name (string)
● category (string)
● price (float)
● quantity (int)

Important:
● id should be auto-generated (incremental)

Sample Data (Optional for Testing):
ID   Name          Category       Price    Quantity
1    Laptop        Electronics    55000    10
2    Smartphone    Electronics    20000    25
3    Chair         Furniture      1500     50
4    Notebook      Stationery     50       200
5    Bottle        Accessories    300      80

Menu-Driven Program:
Your program must display the following menu repeatedly:
1. Add Product
2. View All Products
3. Search Product
4. Update Product
5. Delete Product
6. Exit

● The program should run until the user selects Exit
● Handle invalid menu choices properly

Functional Requirements:
1. Add Product
   ● Accept: name, category, price, quantity
   ● Auto-generate id
   ● Add product to list
2. View All Products
   ● Display all products in a clear format
3. Search Product
   ● Search using: Product ID OR Name (simple match)
   ● Display matching records or a message if not found
4. Update Product
   ● Ask for product ID
   ● Allow updating: name, category, price, quantity
5. Delete Product
   ● Remove product using product ID

Basic Validation Rules:
Apply simple validation:
● Name → cannot be empty
● Category → cannot be empty
● Price → must be > 0
● Quantity → must be ≥ 0

If invalid:
● Show error message
● Ask user to re-enter

Exception Handling:
● Handle invalid inputs using try-except
● Program should not crash

Expected Outcome:
A correct program should:
● Store data in memory using list of dictionaries
● Perform all CRUD operations correctly
● Handle invalid input without crashing
● Display clean and readable output
"""
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Importing Required Libraries and Creating custom Exceptions using Class

from pprint import pprint

class WrongInputError(Exception):
    pass

class EmptyInventoryError(Exception):
    pass

class ProductNotFoundErorr(Exception):
    pass

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
# Hardcoded Input of Products list and declearing id_counter for custom id generation
products = [
    {"id": 1, "name": "Laptop", "category": "Electronics", "price": 55000, "quantity": 10},
    {"id": 2, "name": "Chair", "category": "Furniture", "price": 1500, "quantity": 50}]


id_counter=len(products)

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# For displaying Line in output
def line():
    print("_"* 80)
    return

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Function to view single product avaible in products list- Only Checks single item in list
def view_single_product(products):

    item=products[0]
    print(f"id:{item["id"]}")
    print(f"name: {item["name"]}")
    print(f"category:{item["category"]}")
    print(f"price: {item["price"]}")
    print(f"quantity: {item["quantity"]}")
    line()

#--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Function for viewing all products in product list
def view_all_products(products):

    # Viewing Headers
    print(f"{"Id":^5} {"Name":<15} {"Category":<15} {"Price":>10} {"Quantity":>10}")

    # Iterating through each dictionary of product in list
    for product in products:

        # Displaying in proper format
        print(f"{product["id"]:^5} {product["name"]:<15} {product["category"]:<15} {product["price"]:>10.2f} {product["quantity"]:>10}")


#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# adding products into the products list
def Add_Product(products):
    global id_counter

    # Taking Input from user to add product
    try:
        Prod_name=input("Enter Product Name to Add:")
        Prod_category=input(f"Enter Product category of {Prod_name}:")
        Prod_price=float(input(f"Enter Price of {Prod_name}: "))
        Prod_quantity=int(input(f"Enter Quantity of {Prod_name}: "))

    except:
        raise WrongInputError("Enter Integer/Float Input only for value and quantity")

    Prod_id=id_counter+1
    id_counter+=1

    # Making Dictionary of a single product to add
    product={"id":Prod_id,"name":Prod_name,"category":Prod_category,"price":Prod_price,"quantity":Prod_quantity}

    # appending product in products list
    products.append(product)

    # Printing Message and Returning updated product list
    print(f"Product with {Prod_id=}: {Prod_name} Added Successfully!")
    line()
    return(products)

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Function for Displaying the product list
def View_Products(products):

    # Finding len of products(no of products in inventory)

    if(len(products)==0):
        raise EmptyInventoryError("Inventory is Empty! Please Add Product before Viewing") #Emtpy
    elif(len(products)==1):
        view_single_product(products) # Only One Product
        line()
    else:
        view_all_products(products) # Viewing more than one Product
        line()
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_by_id(products):
    try:
        id_search=int(input("Enter a ID to Search: "))
    except:
        raise WrongInputError("Enter Integer ID Only !")

    # Finding product in List
    for product in products:
        if(product["id"]==id_search):
            print(f"Product with id:{id_search} FOUND !")
            # Here if id matches then whole dictionary is passed in single view as list
            return(view_single_product([product]))

    raise ProductNotFoundErorr(f"Product with ID: {"id_search"} NOT FOUND in Inventory !")

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def Search_by_name(products):

    name_search=input("Enter a NAME to Search: ")
    found=0 # If no product is found

    # Finding product in List
    for product in products:
        if(product["name"]==name_search): # Searching Name in dictionaries
            view_single_product([product["name"]]) 
            found+=1 # Indicating 1 Product is found

    print(f"{found} products Found...")
    
    if(found):
        pass
    else:
        raise ProductNotFoundErorr(f"Product with NAME: {"name_search"} NOT FOUND in Inventory !")
        
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def Update_Products():
    try:
        # Taking Valid Input
        id_update = int(input("Enter a ID of Product to Update: "))
        print("Input ENTER to keep same Value")
    except ValueError:
        raise WrongInputError("Enter Integer ID Only !")
        
    for product in products:
        # finding product to update using loops
        if product["id"] == id_update:
            try:
                # 1. NAME
                Prod_name = input(f"Enter Product Name to Update (Current {product['name']}): ")
                if Prod_name:
                    product["name"] = Prod_name
                    print(f"Updated Name of {product['id']} to {Prod_name}")
                else:
                    print(f"Not Updated. {product['name']} is Retained")
                    
                # 2. CATEGORY
                Prod_category = input(f"Enter Product category to Update (Current {product['category']}): ")
                if Prod_category:
                    product["category"] = Prod_category
                    print(f"Updated Category of {product['id']} to {Prod_category}")
                else:
                    print(f"Not Updated. {product['category']} is Retained")

                # 3. PRICE
                Prod_price = input(f"Enter Price to Update (Current {product['price']}): ")
                if Prod_price:
                    Prod_price = float(Prod_price)
                    product["price"] = Prod_price
                    print(f"Updated Price of {product['id']} to {Prod_price}")
                else:
                    print(f"Not Updated. {product['price']} is Retained")

                # 4. QUANTITY
                Prod_quantity = input(f"Enter Quantity to Update (Current {product['quantity']}): ")
                if Prod_quantity:
                    Prod_quantity = int(Prod_quantity)
                    product["quantity"] = Prod_quantity
                    print(f"Updated Quantity of {product['id']} to {Prod_quantity}")
                else:
                    print(f"Not Updated. {product['quantity']} is Retained")

                line()

                return()

            except ValueError:
                raise WrongInputError("Enter Integer/Float Input only for value and quantity")
                
    # Interation finishes without returning, product wasn't found in Inventory
    raise ProductNotFoundErorr(f"Product with ID: {id_update} NOT FOUND in Inventory !")

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Delete_Product():
    try:
        # Taking Valid Input
        id_delete=int(input("Enter a ID of Product to Delete: "))
    except:
        raise WrongInputError("Enter Integer ID Only !")
    
    for product in products:

        # finding product to delete using loops
        if(product["id"]==id_delete):
            print(f"Product with id:{product["id"]} FOUND")
            line()

            # Delete Confirmation?
            delete_confirm=input("Do you wish to Delete this product yes/no(NO): ")

            # Yes
            if(delete_confirm.lower().strip()=="yes"):

                # removing product(dict) from list
                products.remove(product)
                print("Product Deleted Successfull !")
                return()
            else:
                # NO 
                print("Returning...")
                return()
    
    # If not deleted and returned means id not found
    raise ProductNotFoundErorr(f"Product with ID: {"id_search"} NOT FOUND in Inventory !")

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def Search_Products(products):

    # Searching products using id or name
    print("Choose Your Searching Method")
    print("1. Search Product by ID")
    print("2. Search Product by Name")
    print("3.Exit")
    
    line()
    try:
        search_choice=int(input("Enter Your Searching Choice: "))
    except:
        raise WrongInputError("Search Choice Must be Integer Only !")

    if(search_choice not in (1,2,3)):
        raise WrongInputError("Search Choice Must be 1,2 or 3 Only !")

    # If Valid Choice
    if(search_choice==1):
        product=Search_by_id(products)
        print(product)
    elif(search_choice==2):
        Search_by_name(products)
    else:
        print("...Exiting...")
        line()
        return()

#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def main():
    line()
    global products

    # Printing Welcome Message
    welcome="*** WELCOME TO PRODUCT INVENTORY MANAGEMENT SYSTEM ***"
    print(f"{welcome:^20}")
    line()

    # Infinte Looping
    while(True):
        try:
            # Getting Choice From Menu Function 
            choice=Menu()

            # Performing Match according to case of choice
            match(choice):
                case(1):
                    Add_Product(products)
                case(2):
                    View_Products(products)
                case(3):
                    Search_Products(products)
                case(4):
                    Update_Products()
                case(5):
                    Delete_Product()
                case(6):
                    line()
                    print("Product Inventory Management System ")
                    break
        except WrongInputError as er:
            print(f"caught WrongInputError: {er}")
            line()
            continue

        except Exception as er:
            print(f"caught generic Exception: {er}")
            line()
            continue

    return(products)
#------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Menu():

    """The VALID CHOICE  is received from USER and display is printed which is our main menu of System further more Invalid Input error are raised for 
    wrong Inputs. Choice is returned in main to choice variable"""

    pprint("Choose Your Choice:")
    display=(
"""    1. Add Product 
    2. View All Products 
    3. Search Product 
    4. Update Product
    5. Delete Product
    6. Exit""")    
    
    try:
        print(display)
        line()

        choice = int(input("Enter your Choice to Perform: "))
            
    except:
        raise WrongInputError("Input Choice must be Integer Only!")

    if(choice<1 or choice>6):
        raise WrongInputError("Choice should be between 1 and 6 Only!")

    return(choice)    
            
main()



