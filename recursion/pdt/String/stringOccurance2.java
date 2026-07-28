
import java.util.Scanner;

public class stringOccurance2 {
    public String occ(String s1){
        if(s1.length()==0){
            return "";

        }
        String ans = occ(s1.substring(1));

        if(s1.charAt(0) != 'a'){
            return s1.charAt(0)+ans;                   //concatination linear time time complexity 1
        }
        else{
            return ans;
        }
    }

    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string");
        String s1 = sc.nextLine();
       

        stringOccurance2 obj = new stringOccurance2();
        System.out.println(obj.occ(s1));
        
    }
    
}

