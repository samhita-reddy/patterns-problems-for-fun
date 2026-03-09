n = int(input("enter the number: "))
# 123 = 1^3 +2^3 +3^3- armstrong number
power = len(str(n))
temp = n
sum = 0

while(n>0):
    digit = n % 10
    sum = sum + digit ** power
    n = n//10

if(sum==temp):
    print("THE NUMBER IS AN ARMSTRONG NUMBER")
else:
    print("THE NUMBER IS not AN ARMSTRONG NUMBER")

