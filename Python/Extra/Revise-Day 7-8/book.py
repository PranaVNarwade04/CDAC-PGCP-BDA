class Book:
    def __init__(self, title,author):
        self.title=title
        self.author=author

    def __str__(self):
        return (f"{self.title}, {self.author}")

def main():
    b1=Book("let us c","Y kanitkar")
    b2=Book ("starting with python ","Sumita Arora")
    print (b1)
    print(b2)
main()    
        
