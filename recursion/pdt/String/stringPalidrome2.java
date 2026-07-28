import java.util.Scanner;

public class stringPalidrome2 {
    public boolean palidrome(String s1,int idx, int n){
        if (idx >= n) {
            return true;
        }
        if(s1.charAt(idx)!=(s1.charAt(n))){
            return false;
        } 

        return palidrome(s1,idx+1,n-1);
        
        

    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
       

        System.out.println("Enter string");

        stringPalidrome2 p=new stringPalidrome2();
        boolean x=p.palidrome(s1,0, s1.length()-1);
       

         if(x==true){
            System.out.println("equal");
        }
        else{
            System.out.println("not equal");

        }
        
    }    
}

