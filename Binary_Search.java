public class Binary_Search {
    public static int binary_search(int arr[], int key){
        int start = 0, end = arr.length - 1;
        while(start <= end){
            int mid = (start + end) / 2;
            if(arr[mid] == key){
                return mid;
            }
            if(arr[mid] < key){ //right
                start = mid + 1;
            }
            else{ //left
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10,12,14};
        int key = 10;
        System.out.print("Index: " + binary_search(arr, key));
    }
}
