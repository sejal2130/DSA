package sortingSearching.question;

import java.util.Scanner;

public class mobileButton {

    public void best(String hk[],String s,String currs){
        if(s.length() ==0){
            System.out.println(currs);
            return;
            
        }
        int curr = s.charAt(0) -'0';
        String currvalue = hk[curr];

        for (int i = 0; i < currvalue.length(); i++) {
            best(hk, s.substring(1), currs+currvalue.charAt(i));
            
        }



    }

       public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);

       String s= sc.next();
       String hk[] = {"","","abc", "def","ghi","jkl","mno","pqrs","tuv","wxy"};
                    // 0 1     2     3     4     5      6    7     8      9
       
       mobileButton b = new mobileButton();
       b.best(hk, s," ");
    }
    
}
