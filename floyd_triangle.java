public class floyd_triangle {
    public static void floyds_triangle(int n){
        int counter = 1;
        //inner loop
        for(int i=1;i<=n;i++){
            //outer loop
            for(int j=1;j<=i;j++){
                System.out.print(counter+" ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        floyds_triangle(5);
    }
}
