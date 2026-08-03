package sortingSearching.question;
import java.util.Scanner;

public class p2negativepostive {
    public void swap(int arr[], int l, int r,int n){
        int pivot =0;
        int count =0;

        for (int i = 0; i < n; i++) {
            if(pivot > arr[i]){
                count++;
            }
        }
        int pivotidx = count-1;
        int i=l,j=r;
        while(i<pivotidx && j>pivotidx){
            // Move i until a positive number is found
            while (i < n && arr[i] < 0) {
                i++;
            }

            // Move j until a negative number is found
            while (j >= 0 && arr[j] >= 0) {
                j--;
            }
            if(arr[i]>0 && arr[j]<0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            i++;
            j--;

        }
    }

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       int [] arr = new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }

        p2negativepostive b = new p2negativepostive();
       b.swap(arr, 0, n - 1,n);

        for (int i = 0; i < n; i++) {
           System.out.println(arr[i]);
       }
    }
    
}
