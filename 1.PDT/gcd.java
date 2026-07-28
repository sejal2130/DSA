import java.util.Scanner;

class gcd {

    public int hcf(int x,int y) {
     

        while (x%y != 0) {
           int  rem =x%y;           //euclid's algorithm - it says that gcd(x,y)=gcd(y,x%y)
           x=y;                     //euclid's algorithm - it says that gcd(x,0)= x
           y=rem; 
        }

        return y ;
    }

    public static void main(String[] args) {
        solution obj = new solution();

         Scanner sc= new Scanner(System.in);
        System.out.println("enter x and y:");
        int x=sc.nextInt();
        int y=sc.nextInt();
        gcd f1 = new gcd();
        System.out.println( f1.hcf(x,y));

    }
}
