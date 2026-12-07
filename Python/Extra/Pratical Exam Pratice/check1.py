catalog = [
    {"id": 1, "name": "Python Programming", "author": "John Zelle","genre":"Techinical", "price": 650.00, "copies": 15},
    {"id": 2, "name": "Clean Code", "author": "Robert Martin","genre":"Techinical", "price": 950, "copies": 8},
    {"id": 3, "name": "Harry Potter", "author": "Joanne Rowling","genre":"Fictional", "price": 3100, "copies": 25},
    {"id": 4, "name": "Hari Hari", "author": "Joan Row","genre":"Fictional", "price": 3100, "copies": 25}]

print(catalog)
print("-"*100)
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

    if(not found):
        raise Exception(f"No Book of Author:{search_author} is Found")
    else:
        print(f"{found} Records Found ! For Author:{search_author}")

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
# search_author=input("Ënter Author of Book to Search: ").strip().title()
# slice_len=len(search_author)

# print(f"{slice_len=}")

# for book in catalog:
#     print(book["author"][:slice_len])

student={"id": 1, "name": "Python Programming", "author": "John Zelle","genre":"Techinical", "price": 650.00, "copies": 15}
file_path="test.txt"
with open(file_path,mode="w") as f1:
    
    f1.write(f"id {str(student["id"])}")

#---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
