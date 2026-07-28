import java.util.*;
public class maxRecursion {
    public int maxo(int arr[],int idx){

        if(idx == arr.length-1){
            return arr[idx];
        }

        int smallans =maxo(arr,idx+1);
        return Math.max(arr[idx], smallans);


    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("print size of array");
        int n= sc.nextInt();

        int arr[] = new int[n];
        

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        maxRecursion m = new maxRecursion();
        System.out.println(m.maxo(arr,0));



    }
    
}
