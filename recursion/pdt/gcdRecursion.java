import java.util.Scanner;

public class gcdRecursion{

    public int f(int x, int y){
        if(y==0){
            return x;
        }
        
        return f(y, x % y);

        }                   //euclid's algorithm - it says that gcd(x,y)=gcd(y,x%y)
                           //euclid's algorithm - it says that gcd(x,0)= x
           

    
    
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter p and q:");
        int x=sc.nextInt();
        int y=sc.nextInt();
        gcdRecursion xp1 = new gcdRecursion();
        System.out.println( xp1.f(x,y));
        
    }
    
}
