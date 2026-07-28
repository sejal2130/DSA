package sortingSearching;
import java.util.Scanner;

public class quickpr {
    public void swap(int arr[],int i, int j){
        int temp2 = arr[i];
            arr[i] = arr[j];
            arr[j] = temp2;
    }

    public void sort(int arr[],int left, int right){
        // base condition
        if(left>=right){
            return;
        }

        int count=0;
        for (int i = left+1; i < right; i++) {
        if(arr[left]>arr[i]){
            count++;
        }    
        }

        int pivotidx = left+count;
        swap(arr, left, pivotidx);

        
        // 7i 8 5(p) 9 3j
        int pivot = arr[pivotidx];
        int i=left;
        int j=right;

        while(i< pivotidx && j> pivotidx){
            while(arr[i]<pivot) {i++;}
            while(arr[j]>pivot) {j--;}
            if(i< pivotidx && j> pivotidx){
            swap(arr, i, j);
            i++;
            j--;
            }
        }

        sort(arr, left, pivotidx-1);
        sort(arr, pivotidx+1, right);
        
    }

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       int [] arr = new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }

       quickpr b = new quickpr();
       b.sort(arr, 0, n - 1);

        for (int i = 0; i < n; i++) {
           System.out.println(arr[i]);
       }
    }
    
}
