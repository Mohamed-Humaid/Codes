public class Hollow_Rectangle {
    public static void hollow_rectangle(int row, int col){
        //row
        for(int i=1; i<=row; i++){
            //column
            for(int j=1; j<=col; j++){
                if (i==1 || i==row || j==1 || j==col){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        hollow_rectangle(4,5);
    }
}
