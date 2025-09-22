import java.util.*;
public class Fibonacci {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();
        int first=0;
        int second=1;
        int third = 0;
        for(int i=2;i<=n;i++){
            third = first + second;
            first = second;
            second = third;
        }
        System.out.printf("%d",third);
        sc.close();
    }
}
