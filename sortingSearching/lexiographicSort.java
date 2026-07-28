package sortingSearching;

import java.util.Scanner;

public class lexiographicSort {
    public void sort(String[] arr, int n){
        for (int i = 0; i < n-1; i++) {
            int min=i;
            for (int j = i+1; j < n; j++) {
                if(arr[j].compareTo(arr[min])< 0){
                    min =j;
                }
                
            }
            String temp= arr[i];
            arr[i]=arr[min];
            arr[min]= temp;

            
        }

    }

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       int n= sc.nextInt();
       String [] arr = new String[n];
       for(int i=0;i<n;i++){
        arr[i]=sc.next();
       }

       for(int i=0;i<n;i++){
        System.out.println(arr[i]);
       }

       lexiographicSort b = new lexiographicSort();
       b.sort(arr, n);

       System.out.println("Sorted Array:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
    
}
