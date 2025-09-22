import java.util.*;
public class Functions_Sum {
    public static int sum(int a, int b){
        int Sum = a + b;
        return Sum;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a:");
        int a = sc.nextInt();
        System.out.print("Enter the value of b:");
        int b = sc.nextInt();
        int result = sum(a,b);
        System.out.printf("Result: %d",result);
        sc.close();
    }  
}
