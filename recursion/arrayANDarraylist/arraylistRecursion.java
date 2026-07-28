package array;
import java.util.*;
public class arraylistRecursion {

    public void recursion(ArrayList<Integer> arr,int target,int idx){
        if(idx==arr.size()){
            return;
        }
        if(arr.get(idx)==target){
            System.out.println(idx);
        }
        recursion(arr,target,idx+1);

    }
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        ArrayList<Integer> arr = new ArrayList<>();
       
        arr.add(9);
        arr.add(1);
        arr.add(4);
        arr.add(3);
        arr.add(2);

        System.out.println("target value");
        int target=sc.nextInt();

        arraylistRecursion a = new arraylistRecursion();
        a.recursion(arr,target,0);


    }
    
}
