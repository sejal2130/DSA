
import java.util.Scanner;

public class stringReverse {
    public String rev(String s1){
        if(s1.length()==0){                        // base case
            return "";
        }
        // Reverse the remaining string            // remaining work
        String ans = rev(s1.substring(1));

        // Add the first character at the end      //self work
        return ans + s1.charAt(0);
    }

        

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string");
        String s1 = sc.nextLine();
       

        stringReverse obj = new stringReverse();
        System.out.println(obj.rev(s1));
        
    }
    
}

