import java.util.Scanner;

class increasing {

    public void p(int n){
        if (n == 0) {          // Base condition also called as halting condition
            return;
        }


         p(n-1);
        System.out.println(n); // self work
       
        
        
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter n:");
        int n=sc.nextInt();
       increasing f1 = new increasing();
        f1.p(n);
    }
}