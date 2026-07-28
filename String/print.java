package String;

import java.util.Scanner;

public class print {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string");
        String s1 = sc.nextLine();
         System.out.println("Enter string");
        String s2 = sc.nextLine();

        for(int i=0;i<s1.length();i++){
            System.out.println(s1.charAt(i));
             
        }

         for(int i=0;i<s1.length();i++){
            System.out.println(s2.charAt(i));
             
        }

        System.out.println(s1+s2);

        System.out.println(s1.substring(2,4));
    }
    
}
