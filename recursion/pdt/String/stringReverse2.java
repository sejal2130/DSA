
import java.util.Scanner;

public class stringReverse2 {
    public String rev(String s1,int idx){
        if(idx== s1.length()){
            return "";

        }
        
        String ans= rev(s1,idx+1);
        return ans+s1.charAt(idx);
        
       
    }

        

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string");
        String s1 = sc.nextLine();
        
       

        stringReverse2 obj = new stringReverse2();
        System.out.println(obj.rev(s1,0));
        
    }
    
}

