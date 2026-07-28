
    import java.util.ArrayList;
import java.util.Scanner;

public class pdtArrayadditionsubsequence2 {
    public void sub(int arr[],int idx,int n, int currs){
        ArrayList<Integer> ans = new ArrayList<>();
        if (idx == arr.length) {
            System.out.println(currs);
            return;
}
      
        sub(arr,idx+1,n,currs); // not include
        sub(arr,idx+1,n,currs+arr[idx]); // include
        return;


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr =new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            
        }
        pdtArrayadditionsubsequence2 p = new pdtArrayadditionsubsequence2();
        p.sub(arr,0,n,0); 
    }
    
}

