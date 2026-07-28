
    import java.util.ArrayList;
import java.util.Scanner;

public class pdtArrayadditionsubsequence {
    public ArrayList<Integer> sub(int arr[],int idx){
        ArrayList<Integer> ans = new ArrayList<>();
        if (idx == arr.length) {
        ans.add(0);
        return ans;
}
          
        int curr= arr[idx];
        
        ArrayList<Integer> smallans = sub(arr, idx + 1);

        for (Integer ss : smallans){
            ans.add(ss);
            ans.add(ss + curr);
            
        }
        return ans;


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr =new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            
        }
        pdtArrayadditionsubsequence p = new pdtArrayadditionsubsequence();
        System.out.println(p.sub(arr,0)); 
    }
    
}

