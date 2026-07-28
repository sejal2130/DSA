
import java.util.ArrayList;
import java.util.Scanner;


public class pdtSubsequences3{
    public ArrayList<String> subs(ArrayList<String> arr ){
        ArrayList<String> ans = new ArrayList<>();
        if(arr.size()==0){
            ans.add("");
            return ans;
        }

        String curr = arr.get(0);
        ArrayList<String> smallans = subs(new ArrayList<>(arr.subList(1, arr.size())));
        for(String ss:smallans){
            ans.add(ss);
            ans.add(curr+ss);
        }
        return ans;


        
    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number of elements");
    int n= sc.nextInt();
    ArrayList<String> arr= new ArrayList<>();
    for (int i = 0; i < n; i++) {
        arr.add(sc.next());
    }
    for(String s : arr){
        System.out.println(s);
    }


    pdtSubsequences3 p = new pdtSubsequences3();
    System.out.println(p.subs(arr));
    }
}