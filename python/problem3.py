# def fun1(a,b,c):
#     if(a>b and a>c):
#         print("maximum number is:",a)
#     elif(b>a and b>c):
#         print("maximum number is: ",b)
#     else:
#         print("maximum number is: ",c)
# print(fun1(12,36,1))
def pattern(n):
    if(n==0):
        return  
    print("*"* n)
    # print(" "* (n-1))
    pattern(n-1)
print(pattern(4))