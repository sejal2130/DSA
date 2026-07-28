
public class stringSubsequence2 {
    
    public void sequence(String s,String currans){
      
        if (s.length() == 0) {
            System.out.println(currans);
            return;
        }

        
        char curr= s.charAt(0);
        String rs=s.substring(1);

        // Don't choose the current character
        sequence(rs, currans);

        // Choose the current character
        sequence(rs, currans + curr);
    }

        
    public static void main(String[] args) {
        String s = "abc";

        stringSubsequence2 s1 = new stringSubsequence2();

        System.out.println("Answer:");

        s1.sequence(s, "");
    }
    
}
