
import java.util.*;
public class linearSearch2  {
    public int lin(int arr[] ,int target,int idx){

        if(idx==arr.length){
            return -1;
        }
        if(arr[idx]==target){
            return idx+1;
        }

         return lin(arr,target,idx+1);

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


        System.out.println("target value");
        int target=sc.nextInt();

        linearSearch2  a = new linearSearch2 ();

       System.out.println("Found at"+a.lin(arr,target,1));
    


    }
}

