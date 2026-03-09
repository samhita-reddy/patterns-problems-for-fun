n = int(input("enter the number:"))

for i in range(n):
    for j in range(0,i+1):
        print(chr(65+i),end=" ")
    print()