package sortingSearching;
import java.util.Scanner;

public class countSorting {

    public void sort(int arr[], int n){     // arr = 2 3 2 4 4 2
        
        int max=arr[0];
        for (int i = 0; i < n; i++) {       // function also used findmax()
           if(max<arr[i]){
             max=arr[i];
           }
        }
       
        int count[] = new int[max+1];
       
           for (int i = 0; i < arr.length; i++) {
            count[arr[i]]++;          // 0 1 2 3 4 // it basically increases count 1 at place where index is
            }                         // 0 0 3 1 2 
            int k=0;
            for (int i = 0; i < count.length; i++) {
                for (int j = 0; j < count[i]; j++) {
                    arr[k]=i;
                    k++;
                    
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

       

       countSorting b = new  countSorting();
       b.sort(arr, n);
    }
    
}

