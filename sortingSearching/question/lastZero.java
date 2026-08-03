package sortingSearching.question;

import java.util.Scanner;

public class lastZero {
     public void sort(int arr[], int n){

        for (int i = 0; i < n-1; i++) {
             for (int j = 0; j < n - 1 - i; j++) {

            if (arr[j] == 0 && arr[j + 1] != 0 ) { // && arr[j + 1] != 0 to stop extra iteration optional

                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
        } 
    }     
        
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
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

       lastZero b = new lastZero();
       b.sort(arr, n);
    }
    
}
