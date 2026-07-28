package sortingSearching;
import java.util.Scanner;

public class mergeSorting {
    public void merge(int arr[], int l,int mid, int r){
         
        int n1 = mid - l + 1;           // left array
        int left[]= new int[n1];


        int n2 = r - mid;              // right array
        int right[] = new int[n2];

        
                                        // arr=left+right;

        for (int i = 0; i < n1; i++) {      // copy all array's left side start from l=0 to mid 
            left[i] = arr[l + i];
        }
        for ( int j = 0; j < n2; j++) {     // copy all array's right side start from mid+1 to ending length r=n
            right[j] = arr[mid + 1 + j];
        }



       
        int i = 0;                     // i , j, k declared 
        int j = 0;
        int k = l;



        while(i<n1 && j<n2){
            if(left[i]<=right[j]){    // while i<n1 && j<n2
                 arr[k++]=left[i++];
                   
                }
                else{
                    arr[k++]=right[j++];
                    
                }
            }

            while(i<n1){
                arr[k++]=left[i++];
                
            }

            while(j<n2){
                arr[k++]=right[j++];
                // k++;
                // j++;
           }

           
}



    public void sort(int arr[], int l, int r) {

        if(l>=r){
            return;
        }

        int mid = (l+r)/2;
        sort(arr, l, mid);
        sort(arr, mid + 1, r);
        merge(arr,l,mid,r);
    }
    
   
     
    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       int [] arr = new int[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
       }

       

       mergeSorting b = new mergeSorting();
       b.sort(arr, 0,n-1);

       for (int i = 0; i < n; i++) {
    System.out.print(arr[i] + " ");

    }
    
}
}
