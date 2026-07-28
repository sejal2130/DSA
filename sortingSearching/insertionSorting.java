package sortingSearching;
import java.util.Scanner;

public class insertionSorting  {

    public void sort(int arr[], int n){
        for(int i=1;i<n-1;i++){
             int j=i;
             while(j>0 &&arr[j-1]>arr[j] ){
                int temp=arr[j];
                arr[j]=arr[j-1];
                arr[j-1]=temp;

                j--;
            }
        }
    }
    
    

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       int [] arr = new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }

       for(int i=0;i<n;i++){
        System.out.println(arr[i]);
       }

       insertionSorting b = new  insertionSorting();
       b.sort(arr, n);
    }
    
}

