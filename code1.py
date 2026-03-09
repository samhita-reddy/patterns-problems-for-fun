n = int(input("enter the number of elements in the array:"))
print("enter elements in the array")
arr=[]
for i in range(n):
    arr.append(int(input(f"{i}th element:")))

max=arr[0]
for i in range(n):
    if(arr[i]>max):
     max=arr[i]
print(max)