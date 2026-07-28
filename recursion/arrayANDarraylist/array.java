package array;
import java.util.Scanner;

public class array {

    // Recursive method to print array
    public void printArr(int arr[], int index) {

        // Base case
        if(index ==arr.length){
            return ;
        }
       

        // Print current element   self work
        System.out.println(arr[index]);
      
        // Recursive call
        printArr(arr,index+1);
        
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        array obj = new array();
        System.out.println("Array elements are:");
        obj.printArr(arr, 0);

        sc.close();
    }
}