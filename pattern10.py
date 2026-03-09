n = int(input("enter the number:"))
count = 1
j = 0
for i in range(n):
    for j in range(i+1):
        print(count,end=" ")
        count = count+1
    print()