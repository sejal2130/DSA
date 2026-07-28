
import java.util.*;
public class linearSearch1  {
    public boolean lin(int arr[] ,int target,int idx){
    
      if(arr[idx]==arr.length){
        return false;
      }
      if(arr[idx]== target){
        return true;
      }
      return lin(arr ,target ,idx+1);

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

        linearSearch1  a = new linearSearch1 ();
        if(a.lin(arr,target,1)){
            System.out.println("found");
        }
        else{
            System.out.println("not found");
        }


    }
}

