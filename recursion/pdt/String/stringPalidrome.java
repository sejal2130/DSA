import java.util.Scanner;

public class stringPalidrome {
    public String palidrome(String s1,String s2,int idx){
        if(s1.length() ==idx){
            return "";
        }
        
        s2= palidrome(s1,s2,idx+1);
        return s2=s2+s1.charAt(idx);

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2= "";

        System.out.println("Enter string");

        stringPalidrome p=new stringPalidrome();
        s2=p.palidrome(s1,s2,0);
        if(s1.equals(s2)){
            System.out.println("equal");
        }
        else{
            System.out.println("not equal");

        }

    }    
}
