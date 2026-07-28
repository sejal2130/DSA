import java.util.Scanner;

public class fibonacii {

    public int fibo(int n){
        if(n==0 || n==1){
            return n;
        }
        
        int prev = fibo(n-1);
        int Prevprev = fibo(n-2);

        return prev + Prevprev ;
        }
    

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
        fibonacii f1 = new fibonacii();
        System.out.println( f1.fibo(n));
        
    }
}
    
