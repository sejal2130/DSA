import java.util.Scanner;

public class sum {

    public int summ(int n){
        int sumi;
        if(n==0){
            return 0;

        }

        sumi = n+summ(n-1);
        return sumi;


    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
        sum f1 = new sum();
        System.out.println( f1.summ(n));
        
    }
    
}
