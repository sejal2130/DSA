import java.util.Scanner;

public class pToq2 {

    public int f(int p, int q){
        int small = f(p, q/2);
        if(q<=0){
            return 1;
        }
        else if(q%2==0){
            int total =  small* small;
            return total;
        }
        else{
             int total2 = small* small*p; // call small so space and time complexity is saved
             return total2;
        }

    }
    
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter p and q:");
        int p=sc.nextInt();
        int q=sc.nextInt();
        pToq2 pp1 = new pToq2();
        System.out.println( pp1.f(p,q));
        
    }
    
}
