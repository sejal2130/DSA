import java.util.Scanner;
public class sumDigit {

    public int summ(int n){

        if(n>=0 && 9<=n){
            return 0;

        }

        int digit =n%10;
        int n2=n/10;
        int sumi = digit+summ(n2);
        return sumi;


    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
        sumDigit f1 = new sumDigit();
        System.out.println( f1.summ(n));
        
    }
    
}

