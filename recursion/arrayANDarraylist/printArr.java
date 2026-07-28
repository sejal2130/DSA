 import java.util.Scanner;
public class printArr{

    public void printarr(int arr[]){
        System.out.println("elements are");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
            
        }
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter siz of elements");
        int n = sc.nextInt();

        System.out.println("enter elements");
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        printArr a = new  printArr();
        a.printarr(arr);
    }
}
