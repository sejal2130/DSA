package sortingSearching;
import java.util.Scanner;

public class quickSorting {

    public void sort(int arr[],int left, int right){
        // base condition
        if(left>=right){
            return;
        }


        // count
       int count=0;
       for (int i = left + 1; i <= right; i++) {
            if(arr[left]>arr[i]){
                count++;
            }
        }



       //pivot index is current subarray
       int pivotidx = left +count;
       
        int temp =arr[left];
        arr[left]= arr[pivotidx];
        arr[pivotidx]=temp;           // swap first pivot with its position i.e it's pivotidx
      

        int pivot = arr[pivotidx];


        int i=left;
        int j=right;
      
      while(i < pivotidx && j > pivotidx){
            while (arr[i] < pivot) {
                i++;
            }
            while (arr[j] > pivot) {
                j--;
            }
        //   if (i < pivotidx && j > pivotidx) {
            int temp2 = arr[i];
            arr[i] = arr[j];                       // not complosary because already check
            arr[j] = temp2;
            
            i++;
            j--;
        // }
    }

       sort(arr, left, pivotidx - 1);
       sort(arr, pivotidx + 1, right);

    }

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       int [] arr = new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }


       
       quickSorting b = new quickSorting();
       b.sort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
           System.out.println(arr[i]);
       }
    }
    
}
