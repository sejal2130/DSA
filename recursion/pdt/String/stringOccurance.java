import java.util.Scanner;

public class stringOccurance {
    public String occ(String s1,int idx, String s2){
        if(idx== s1.length()){
            return s2;

        }
         
        if(s1.charAt(idx)!='a'){
           
            s2=s2+s1.charAt(idx);   

        }
        return occ(s1,idx+1,s2);

       


    }
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter string");
        String s1 = sc.nextLine();
        String s2= "";

        stringOccurance obj = new stringOccurance();
        System.out.println(obj.occ(s1,0,s2));
    }
    
}
