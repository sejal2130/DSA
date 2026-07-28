import java.util.*;
public class sumArray {
    public int sumo(int arr[] ,int idx){
        if(idx == arr.length-1){
            return arr[idx];
        }

        int sum= sumo(arr, idx+1);
        return arr[idx]+sum;

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter size of array");
        int n= sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter elements");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();

        }

        sumArray a = new sumArray();
        System.out.println(a.sumo(arr,0));


    }
}
