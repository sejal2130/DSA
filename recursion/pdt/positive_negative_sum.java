 import java.util.Scanner;

public class positive_negative_sum {

    public int f(int n){

        if(n==0){
            return 0;
        }
        
        
        if(n%2==0){
            int sum2= f(n-1)-n;
             return sum2;

        }
        else{
             int sum1= f(n-1)+n;
             return sum1;
        }


    }
    
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
        positive_negative_sum p1 = new positive_negative_sum();
        
       
        System.out.println( p1.f(n));
    
    }
    
}

