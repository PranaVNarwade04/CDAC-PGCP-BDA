"""
 |

"""
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

class WrongInputError(Exception):
    pass

class EmptyCatalogError(Exception):
    pass

class  NoSuchItemFoundError(Exception):
    pass

class BookNotFoundError(Exception):
    pass

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Default Input

catalog = [
    {"id": 1, "name": "Python Programming", "author": "John Zelle","genre":"Techinical", "price": 650.00, "copies": 15},
    {"id": 2, "name": "Clean Code", "author": "Robert Martin","genre":"Techinical", "price": 950, "copies": 8},
    {"id": 3, "name": "Harry Potter", "author": "Joanne Rowling","genre":"Fictional", "price": 3100, "copies": 25}]

id_counter=len(catalog)
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def is_empty(string):
    if(string==""):
        return(True)
    else:
        return(False)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def line():
    print(100*"-")
    return()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Add_Book(catalog):

    global id_counter
    print("You Choose Adding Book")
    line()
    try:
        book_name=input("Enter Name of Book to Add: ").strip().title()
        if(is_empty(book_name)):
            raise WrongInputError("Book Name to be Added cant be Empty")
        
        book_author=input(f"Enter Author of {book_name} to Add: ").strip().title()
        if(is_empty(book_author)):
            raise WrongInputError("Book Author to be Added cant be Empty")

        book_genre=input(f"Enter Genre of {book_name} to Add: ").strip().title()
        if(is_empty(book_genre)):
            raise WrongInputError("Book Genre to be Added cant be Empty")
        
        book_price=round(float(input(f"Enter price of {book_name} to Add :")),2)
        if(book_price<=0):
            raise WrongInputError("Book Price must be Positive Only!")

        book_copies=int(input(f"Enter copies of {book_name} to Add :"))
        if(book_copies<0):
            raise WrongInputError("Book Copies cant be Negitive!")

        book_id=id_counter+1
        id_counter+=1

        book={"id":book_id,"name":book_name,"author":book_author,"genre":book_genre,"price":book_price,"copies":book_copies}
        catalog.append(book)

        print(f"Book with id:{book_id} has Added Successfully in Catalog!")
        line()
        return(catalog)

    except Exception as ex:
        print(f"Caught: {ex}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise EmptyCatalogError("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")
    line()

    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_by_ID(catalog):

    try:
        search_id=int(input("Ënter id of Book: "))

    except:
        raise WrongInputError("ID to Search must be Integer Only!")

    for book in catalog:
        if(book["id"]==search_id):
            line()
            View_Catalog([book])
            return(book) # Dictionary is returned

    raise NoSuchItemFoundError(f"No Book of id:{search_id} is Found")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_by_Title(catalog):

    search_title=input("Ënter Title of Book: ").strip().title()
    found=0
    slice_len=len(search_title)

    for book in catalog:
        if(book["name"][:slice_len]==search_title): # Slicing till the len of input so we can provide result accordingly
            line()
            View_Catalog([book])
            found+=1
            line()

    if(not found):
        raise NoSuchItemFoundError(f"No Book of title:{search_title} is Found")
    else:
        print(f"{found} Records Found ! For Title:{search_title}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Search_by_Author(catalog):

    search_author=input("Ënter Author of Book to Search: ").strip().title()
    found=0
    slice_len=len(search_author)

    for book in catalog:
        if(book["author"][:slice_len]==search_author):
            View_Catalog([book])
            found+=1
            line()

    if(not found):
        raise Exception(f"No Book of Author:{search_author} is Found")
    else:
        print(f"{found} Records Found ! For Author:{search_author}")


#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
def Search_Books(catalog):
    print("Searching Books")

    
    if(len(catalog)==0):
            raise EmptyCatalogError("Catalog is Empty! Add Books before Searching")
    
    search_display="""
    1.Search by ID
    2.Search by Title
    3.Search by Author"""


    print(search_display)
    line()

    try:
        search_choice=int(input("Ënter Choice to Search: "))

    except:
        raise WrongInputError("Search Choice Must be Integer Only!")
    line()

    match(search_choice):
        case(1):
            Search_by_ID(catalog)

        case(2):
            Search_by_Title(catalog)

        case(3):
            Search_by_Author(catalog)

        case _:
            raise WrongInputError("The Search Choice should be from 1-3 Only!")
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise EmptyCatalogError("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")
    line()

    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------


def Update_Details(catalog):

    book=Search_by_ID(catalog)
    line()

    book_price=book["price"]
    book_copies=book["copies"]

    print("Press ENTER to keep value unchanged")
    print("\n")

    book_price=input(f"Enter Book Price to update current:[{book["price"]}]: ")
    if(book_price==""):
        book_price=book["price"]

    book_price=round(float(book_price),2)

    if(book_price<=0):
        raise WrongInputError("Book Price must be Positive Only!")

    book_copies=input(f"Enter Book Price to update current:[{book["copies"]}]: ")

    if(book_copies==""):
        book_copies=book["copies"]
        
    book_copies=int(book_copies)
    if(book_copies<0):
        raise WrongInputError("Book Copies cant be Negitive!")

    book["price"]=book_price
    book["copies"]=book_copies
    return(catalog)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def View_Catalog(catalog):
    if(len(catalog)==0):
        raise EmptyCatalogError("The Catalog is Empty! Add Books Before Viewing")

        # Viewing Headers
    print(f"{"Id":^5} {"Name":<20} {"Author":<20} {"Genre":<20} {"Price":>12} {"Copies":>10}")
    line()

    # Iterating through each dictionary of product in list
    for student in catalog:

        # Displaying in proper format
        print(f"{student["id"]:^5} {student["name"]:<20} {student["author"]:<20} {student["genre"]:<20} {student["price"]:>10.2f} {student["copies"]:>10}")

    return()
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Delete_Book():
    book=Search_by_ID(catalog)
    line()
    print(f"Book with id:{book["id"]} Found")


    yes_no=input(f"Do you really Wanna Delete Book with title:{book["name"]} yes/no? [NO]: ")
    if(yes_no.strip().lower()[0]=="y"):
        catalog.remove(book)
        print("Book Deleted Successfully!")
        line()
        return()
    else:
        print("Returning to Menu")
        line()
        return()

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Save_to_File(file_path="library"):

    file_path=input("Enter Name of file to save in (dont add .txt):")
    if(file_path.strip()==""):
        file_path="library"

    file_path=file_path+".txt"
    for student in catalog:
        with open(file_path,mode="a") as f1:

            f1.write(f"{str(student["id"])}|{student['name']}|{student["author"]}|{student["genre"]}|{str(student["price"])}|{str(student["copies"])}")
            f1.write("\n")

            # f1.write("-"*80+"\n")ss
            # f1.write(f"ID: {str(student["id"])} \n")
            # f1.write(f"Title: {(student["name"])} \n")
            # f1.write(f"Author: {(student["author"])} \n")
            # f1.write(f"Genre: {(student["genre"])} \n")
            # f1.write(f"Price: {str(student["price"])} \n")
            # f1.write(f"Copies: {str(student["copies"])}]\n")
            # f1.write("\n"+"-"*80)
        

    print(f"Data Successfully Saved in {file_path}")
    return()       

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Load_from_File():

    book_list=[]
    file_path=input("Enter File name to Load Data from: ").strip().lower()
    if(file_path[-4:]!=".txt"):
        file_path=file_path+".txt"

    with open(file_path) as f2:
        for line in f2:
            book_data=line.split("|")
            book_id,book_title,book_author,book_genre,book_price,book_copies=book_data
            book={"id":book_id,"name":book_title,"author":book_author,"genre":book_genre,"price":book_price,"copies":book_copies}
            book_list.append(book)

    print("Loaded Data:")
    print(book_list)

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def main():

    line()
    print("WELCOME TO LIBRARY MANAGEMENT SYSTEM")
    while(True):
        try:
        
            choice=menu()
            match(choice):
                case(1):
                    Add_Book(catalog)

                case(2):
                    View_Catalog(catalog)

                case(3):
                    Search_Books(catalog)

                case(4):
                    Update_Details(catalog)

                case(5):
                    Delete_Book()

                case(6):
                    Save_to_File()

                case(7):
                    Load_from_File()
                case(8):
                    print("...Exiting...!")
                    line()
                    return()
                case _:
                    raise WrongInputError("Choice should be from 1-8 Only!")

        except WrongInputError as ep:
            print(f"Caught: {ep}")

        except Exception as ex:
            print(f"Caught: {ex}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

def menu():

    line()
    print("Available Actions: ")

    display_menu="""
    1.Add Book
    2.View Catalog
    3.Search Books
    4.Update Details
    5.Delete Book
    6.Save to File
    7.Load from File
    8.Exit 
    """
    print(display_menu)
    line()

    try:
        choice=int(input("Enter your choice to perform Action: "))
    except:
        raise WrongInputError("Choice Should be Integer Only!")
    return(choice)
#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Running Code
main()