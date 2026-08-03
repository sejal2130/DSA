package sortingSearching.question;

import java.util.Scanner;

public class p1swap2 {

    public void swap(int arr[], int n) {

        int x = -1;
        int y = -1;

        for (int i = 1; i < n; i++) {

            if (arr[i - 1] > arr[i]) {

                if (x == -1) {
                    x = i - 1;
                    y = i;
                } else {
                    y = i;
                }
            }
        }

        if (x != -1 && y != -1) {
            int temp = arr[x];
            arr[x] = arr[y];
            arr[y] = temp;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        p1swap2 b = new p1swap2();
        b.swap(arr, n);

        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}