import java.util.*;
public class mobileButton {

    public void best(String s, String[] kp, String currs) {

        if (s.length() == 0) {
            System.out.println(currs);
            return;
        }

        int curr = s.charAt(0) - '0'; // 2
        String currvalue= kp[curr]; // abc

        for (int i = 0; i < currvalue.length(); i++) {

            best(s.substring(1), kp, currs + currvalue.charAt(i)); // bc, kp," "+
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.next(); // 256
        System.out.println("enter value");
        String kp[] = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
                      // 0  1     2      3      4      5      6      7       8      9
        mobileButton m = new mobileButton();
        m.best(s, kp, "");

    }
}