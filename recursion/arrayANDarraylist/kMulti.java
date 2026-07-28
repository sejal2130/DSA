import java.util.Scanner;

public class kMulti {

    public int fn(int num, int k){
        if(k==1){                            // if base case is k==1
            return num;
        }
        //  if(k==0){                        // if base case is k==0 
        //     return ;
        // }
        // int mult = num +fn(num,k-1);         // 1st method
        // return mult;
        // recursion
        fn(num,k-1);
        // self work
        
        return num*k;



        
    }
    
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter num and k:");
        int num=sc.nextInt();
        int k=sc.nextInt();
        kMulti px1 = new kMulti();
        for (int i = 1; i < k+1; i++) {       // for loop not use use sout above at num*k
            
        
        System.out.println( px1.fn(num,i));
        }
        
    }
    
}

