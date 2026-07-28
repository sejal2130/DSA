import java.util.ArrayList;

public class stringSequence {

    public ArrayList<String> sequence(String s){
         ArrayList<String> ans = new ArrayList<>();

        if (s.length() == 0){
           
            ans.add("");
            return ans;
        }
        char curr = s.charAt(0);            // a
        ArrayList<String> smallans= sequence(s.substring(1)); // {"bc","b","c",""}
        for(String ss: smallans){
            ans.add(ss);
            ans.add(curr+ss);

        }
        return ans;

        
    }
    public static void main(String[] args) {
        String s="abc";                  // abc
        stringSequence s1 = new stringSequence();
        System.out.println("answer");
        System.out.println(s1.sequence(s));
        
    }
    
}
