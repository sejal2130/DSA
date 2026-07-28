import java.util.ArrayList;
import java.util.Scanner;

public class pdtArraysubsequence {
    public ArrayList<String> sub(String arr[],int idx){
        ArrayList<String> ans = new ArrayList<>();
        if (idx == arr.length) {
        ans.add("");
        return ans;
}
          
        String curr= arr[idx];
        
        ArrayList<String> smallans = sub(arr, idx + 1);

        for (String ss : smallans){
            ans.add(ss);
            ans.add(ss+curr);
            
        }
        return ans;


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr =new String[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.next();
            
        }
        pdtArraysubsequence p = new pdtArraysubsequence();
        System.out.println(p.sub(arr,0)); 
    }
    
}
