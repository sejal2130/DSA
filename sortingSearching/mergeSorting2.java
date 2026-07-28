package sortingSearching;

import java.util.Scanner;

public class mergeSorting2 {

    public void merge(int arr[],int l,int r,int mid){

        int n1= mid-l+1;
        int n2= r-mid;

        int left[] = new int[n1];
        int right[] = new int[n2];

        for (int i = 0; i < n1; i++) {        // copied
            left[i]=arr[l+i];
        }

        for (int j = 0; j < n2; j++) {
            right[j]=arr[mid+1+j];
        }


        int i=0,j=0,k=l;


        while(i<n1 && j<n2){
            if(left[i]<=right[j]){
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
        }

    }
    public void sort(int arr[], int l,int r){
        if(l>=r){
            return;
        }
        int mid=(l+r)/2;
        sort(arr,l,mid);
        sort(arr, mid+1,r);
        merge(arr, l,r,mid);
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

        mergeSorting2 b = new mergeSorting2();
        b.sort(arr, 0, n - 1);

        System.out.println("Sorted Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    
    
}
