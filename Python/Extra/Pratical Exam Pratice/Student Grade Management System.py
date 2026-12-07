"""Automated Grade Evaluation Logic:
•  Marks ≥ 85.0 → Grade A   |   •  Marks ≥ 70.0 and < 85.0 → Grade B
•  Marks ≥ 50.0 and < 70.0 → Grade C   |   •  Marks < 50.0 → Grade F (Fail)

Operational Modules & Functional Requirements

Implement an interactive, menu-driven CLI loop displaying the following choices:
[1] Enroll Student  |  [2] Cohort Directory  |  [3] Query Records  |  [4] Revise Evaluation  |  [5] Purge Record  |  [6] Save
to JSON  |  [7] Load from JSON  |  [8] Terminate

Module A: Student Enrollment & Evaluation Engine

•  Candidate Ingestion: Prompt user for student name, enrolled course/module, and numerical marks obtained (0.0
to 100.0).

•  Identifier & Grade Generation: Automatically calculate unique incremental id and assign letter grade (A/B/C/F)
using the evaluation logic.

•  Registration: Construct the record dictionary and append it into the master cohort list.

Module B: Cohort Reporting & Search System

•  Formatted Cohort View: Print all student records in a structured tabular grid with fixed-width column alignments
(refer to formatting conventions in main.py). Handle empty cohort state gracefully.

•  Multi-Criteria Lookup: Allow searching either by unique Student ID (exact match) OR by Course Name /
Student Name (case-insensitive substring match). Display matching candidate cards or print a clear "No records
found" aler

"""
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

import json


#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Custom Exceptions
class WrongInputError(Exception):
    pass

class EmptyRecordError(Exception):
    pass

class NoRecordsFoundError(Exception):
    pass



#-------------------------------------------------------------------------------------------------------------------------------------------------------------------
def line():
    print("-"*80)
    return()
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

# Default Values

students = [
    {"id": 1, "name": "Aarav Sharma", "course": "Python Core", "marks": 88.5, "grade": "A"},
    {"id": 2, "name": "Diya Patel",   "course": "Data Science", "marks": 74.0, "grade": "B"}]

id_counter=len(students)

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def yes_no():
    y_n=input("Please Enter yes/no to confirm your choice [NO]:")
    if(y_n.lower().strip()!="" and y_n.lower().strip()[0]=="y" ):
        return(True)
    else:
        return(False)
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Grade_Calculator(marks):

    if(marks<0 and marks>100):
        raise WrongInputError("Marks Should be Between 0-100 Only!")

    if(marks>=85):
        return("A")

    elif(marks<85 and marks>=70):
        return("B")

    elif(marks>=50 and marks<70):
        return("C")

    elif(50>marks):
        return("F")

    else:
        raise Exception("Something Went Wrong !")
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Enroll_Student():
    global id_counter
    try:
        stud_name=input("Enter Name of Student to Enroll: ").strip().title()
        stud_course=input("Enter Course of Student to Enroll: ").strip().title()
        stud_marks=float(input("Enter Marks of Student [0-100]: "))
        if(stud_marks<0 or stud_marks>100):
            raise WrongInputError(" Student Marks Must be Between 0-100 Only! ")
    except:
        raise WrongInputError(" Students Marks Must be Integer Only!")

    stud_grade=Grade_Calculator(stud_marks)

    stud_id=id_counter+1
    id_counter+=1

    new_student={"id":stud_id,"name":stud_name,"course":stud_course,"marks":stud_marks,"grade":stud_grade}
    students.append(new_student)
    print("\n")
    print(f"Student with id:{stud_id} and marks:{stud_marks} Added to Students !")
    return()

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def view_single_Record(student):
    line()
    print(f"ID:{student["id"]} \n")
    print(f"Name:{student["name"]} \n")
    print(f"Course:{student["course"]} \n")
    print(f"Marks:{student["marks"]} \n")
    print(f"Grade:{student["grade"]} \n")
    line()
    return()
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Cohort_Dictionary(students):
    if(len(students)==0):
        raise EmptyRecordError("No Records are Present in System! Add Before Viewing...")

    elif(len(students)==1):
        view_single_Record(students[0])

    print(f"| {'ID':^5} {' Name':<20} {'Course':20} {'Marks':^5} {'Grade':^5} |")
    print("| "+"-"*5+"|"+"-"*20+"|"+"-"*20+"|"+"-"*5+"|"+"-"*5+" |")
    for student in students:
        print(f" {student["id"]:^6} {student["name"]:<21} {student["course"]:19} {student["marks"]:^6} {student["grade"]:^5} ")

    line()
    return()
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Query_by_id():
    try:
        query_id=int(input("Enter ID of Student: "))
        found=0
    except:
        raise WrongInputError("ID must be Integer Only!") 

    for student in students:
        if(query_id==student["id"]):
            view_single_Record(student)
            found+=1
            return(student)
    
    if(found):
        print(f"student with id:{query_id}:{found} Records Found!")
        
    else:
        raise NoRecordsFoundError(f"Student with id:{query_id} Not Found in Records!")
        

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Query_by_name():
    query_name=input("Enter Name of Student: ").strip().title()

    found=0
    for student in students:
        if(query_name.lower() in student["name"].lower): # Matching Substring
            view_single_Record(student)
            found+=1

    if(found):
        print(f"student with id:{query_name}:{found} Records Found!")
    else:
        raise NoRecordsFoundError(f"Student with name:{query_name} Not Found in Records!")
        

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Query_by_course():
    query_course=input("Enter Course of Student: ").strip().title()

    found=0
    for student in students:
        if(query_course.lower() in student["course"].lower()):
            view_single_Record(student)
            found+=1

    if(found):
        print(f"student with id:{query_course}:{found} Records Found!")
    else:
        raise NoRecordsFoundError(f"Student with Course:{query_course} Not Found in Records!")
        

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Query_Records(): 
    Query_Menu="""    
    1.Query by ID
    2.Query by Name
    3.Query Course
    """

    print(Query_Menu)
    line()
    
    try:
        choice=int(input("Enter your choice: "))
        line()
    except:
        raise WrongInputError("Choice must be Integer Only!")
    

    if(choice<1 or choice>3):
        raise WrongInputError("Choice must be from 1-3 Only!")

    if(choice==1):
        Query_by_id()
    elif(choice==2):
        Query_by_name()
    elif(choice==3):
        Query_by_course()
    else:
        if(yes_no()):
            print("...Going Back at Menu...")
            line()
            return()

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Revise_Evaluation():

    student=Query_by_id()

    print("Press ENTER to keep Current")

    stud_name = input(f"Enter Name of Student to Enroll, current:[{student['name']}] ").strip().title()
    if(stud_name==""):
        stud_name=student["name"]

    stud_course=input(f"Enter Course of Student to Enroll,current:[{student["course"]}]").strip().title()
    if(stud_course==""):
        stud_course=student["course"]

    stud_marks=input(f"Enter Marks of Student [0-100],current:[{student["marks"]}]: ")
    if(stud_marks==""):
        stud_marks=student["marks"]

    stud_marks=float(stud_marks)
    if(stud_marks<0 or stud_marks>100):
        raise WrongInputError(" Student Marks Must be Between 0-100 Only! ")
    
    stud_grade=Grade_Calculator(stud_marks)

    # Updating Marks
    student["name"]=stud_name
    student["course"]=stud_course
    student["marks"]=stud_marks
    student["grade"]=stud_grade

    return()

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Purge_Record():

    student=Query_by_id()
    if(yes_no()):
        students.remove(student)
        print(f"Student with id:{student["id"]} is Deleted")
        line()
    else:
        print("Returning...")
        line()
        return()

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Save_to_JSON(file_name="file.json"):
    file_name=input("Enter file name: ")
    if(file_name==""):
        file_name="file.json"
        print("Warnimg: File might already have some data!")

    if(not file_name.endswith(".json")):
        file_name=file_name+".json"

    with open(file_name,mode="a") as f1:
        json.dump(students,f1,indent=5)
    print(f"Data Successfully saved in {file_name}")
    return()
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def Load_from_JSON():
    student_list=[]

    file_name=input("Enter file name: ")
    if(file_name==""):
        file_name="file.json"
        print("WARNING: file.json will be Overwritten")

    if(not file_name.endswith(".json")):
        file_name=file_name+".json"

    with open(file_name,mode="r") as f2:
        student_list=json.load(f2)
        
    line()
    for student in student_list:
        print(student)
        

    print(f"Data Successfully Loaded from {file_name}")
    return()
        
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def main():
    

    while(True):
        try:
            choice=menu()

            match(choice):
                case(1):
                    Enroll_Student()

                case(2):
                    Cohort_Dictionary(students)

                case(3):
                    Query_Records()

                case(4):
                    Revise_Evaluation()

                case(5):
                    Purge_Record()

                case(6):
                    Save_to_JSON()

                case(7):
                    Load_from_JSON()

                case(8):
                    if(yes_no()):
                        print("...Exiting...")
                        line()
                        return()
                    else:
                        continue

        except Exception as ex:
            print(f"Caught: {ex}")

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------

def menu():

    line()
    print("Actions Available-")
    menu_display=("""    
    [1] Enroll Student 
    [2] Cohort Directory
    [3] Query Records
    [4] Revise Evaluation
    [5] Purge Record
    [6] Save to JSON
    [7] Load from JSON
    [8] Terminate
    """)

    print(menu_display)
    line()

    try:
        choice=int(input("Enter your choice: "))
    except:
        raise WrongInputError("Choice must be Integer Only!")
    

    if(choice<1 or choice>8):
        raise WrongInputError("Choice must be from 1-8 Only!")
    

    return(choice)

#-------------------------------------------------------------------------------------------------------------------------------------------------------------------
# try:
#     main()
# except Exception as ex:
#     print(f"Caught:{ex}")

main()
#-------------------------------------------------------------------------------------------------------------------------------------------------------------------