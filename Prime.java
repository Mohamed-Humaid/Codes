import java.util.*;
public class Prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=2;
        while(i<n-1){
            if(n%i==0){
                System.out.println("Number is not Prime");
                break;
            }
            else{
                i++;
            }
        }
        if(i==n-1){
            System.out.println("Number is Prime");
        }
        sc.close();
    }
}
