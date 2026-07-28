
import java.util.*;
public class found  {
    public void lin(int arr[] ,int target,int idx){

        if(idx==arr.length){
           
            return;
        }
         if(arr[idx]==target){
                System.out.println(idx);
            }
            
        
            lin(arr,target,idx+1);

        

         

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

        found  a = new found();

       a.lin(arr,target,0);
    


    }
}

