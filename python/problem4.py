f=open("myfile.txt","r")
content=f.read()
if("is" in content):
    print("is is present in the file")    
else:
    print("the word is is not present in the file")
f.close()