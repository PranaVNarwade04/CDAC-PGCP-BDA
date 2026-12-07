def Sentence_Analysis():
    txt=input("Enter a sentence: ")
    print(f"No.of charecters in sentence is {len(txt)}")
    words=txt.split()
    print(f"No.of words in sentence {len(words)}")

Sentence_Analysis()