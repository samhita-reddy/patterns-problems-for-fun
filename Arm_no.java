// armstrong number 
import java.lang.Math;
import java.util.Scanner;
class Arm_no{
    public static void main(String[] args){
                             
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
         int power = String.valueOf(n).length();
        int temp = n;
        int digit,sum=0;
        while(n>0){
        digit = n%10;
        sum = sum + (int)Math.pow(digit,power);
        n = ((int)n)/10;
        }
        if(sum==temp){
            System.out.println("Armstrong");
        }
        else{
            System.out.println("Not Armstrong");
        }
    }
}