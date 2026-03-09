import java.util.Scanner;

class actual_pattern{
    void the_pattern(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j = 0;j<n;j++){
            System.out.print(n+" ");
            }
            System.out.println();
        }
    }
}
public class pattern4 {
    public static void main(String[] args) {
        actual_pattern obj = new actual_pattern();
        obj.the_pattern();
    }
}
