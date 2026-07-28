 
import java.util.*;
public class pdtREverse  {
    public int lin(int n,int rev){
        if (n == 0) {
            return rev;
        }
    
    
        int digit=n%10;
        return lin(n/10,(rev * 10) + digit);
        


    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("enter numbery");
        int n= sc.nextInt();
       

       
         pdtREverse  a = new  pdtREverse();
         System.out.println(a.lin(n,0));
    


    }
}

