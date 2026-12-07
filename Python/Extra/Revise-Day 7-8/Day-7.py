class Student :
    pass
    def __init__(self, name=None,rollno=None,marks=None):
        self.name=name
        self.rollno= rollno
        self.marks= marks

    def markscalc(self, name,rollno,marks):   
        if marks>50:
           print(f"student with {name =}, {rollno =} got {marks =}")
           print("Pass")
           return True
        else:
            print(f"student with {name=}, {rollno=} got {marks=}")
            print("Fail")
            return False
            

def main ():
    std1= Student("hemant",101,65)
    std2= Student("pranav",102,66)
    std3= Student("abhishek",103,67)
    std4= Student()

    std1.markscalc("hemant",101,65)
    std2.markscalc("pranav",102,66)
    std3.markscalc("abhishek",103,67)
    std4.markscalc("Abhay",104,22)

    pass_std=[]
    if(std1.markscalc("hemant",101,65)):
        pass_std.append(std1.name)
    else:
        pass

    if(std2.markscalc("pranav",102,66)):
        pass_std.append(std2.name)
    else:
        pass

    if(std2.markscalc("Abhay",104,22)):
        pass_std.append(std3.name)
    else:
        pass

    print("\n")
    print(pass_std)






main()























    

