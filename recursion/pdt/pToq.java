import java.util.Scanner;

public class pToq {

    public int f(int p, int q){
        if(q<=0){
            return 1;
        }
        int total = p * f(p, q - 1);
        return total;

    }
    
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter p and q:");
        int p=sc.nextInt();
        int q=sc.nextInt();
        pToq p1 = new pToq();
        System.out.println( p1.f(p,q));
        
    }
    
}
