
import java.util.Scanner;

public class factorial {
    public int fact(int n){
        
        
        if(n==0){
            return 1;           // base condition halting condition to cut the loop
        }
        else{
            n=n*fact(n-1);
            return n;
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in); 
        System.out.println("Enter number");
        int n= sc.nextInt();
        factorial f = new factorial();
        System.out.println( f.fact(n));
    }
}
