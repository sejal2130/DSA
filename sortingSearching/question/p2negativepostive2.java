package sortingSearching.question;

import java.util.Scanner;

public class p2negativepostive2 {

    public void rearrange(int arr[], int n) {

        int i = 0;
        int j = n - 1;

        while (i < j) {

            // Move i until a positive number is found
            while (i < n && arr[i] < 0) {
                i++;
            }

            // Move j until a negative number is found
            while (j >= 0 && arr[j] >= 0) {
                j--;
            }

            // Swap if pointers haven't crossed
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        p2negativepostive2 b = new p2negativepostive2();
        b.rearrange(arr, n);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}