import java.util.*;
public class arraylist {

    public ArrayList<Integer>  recursion( ArrayList<Integer> arr,int target,int idx){
         if(idx==arr.size()){               //base case
            return new ArrayList<Integer>();  //return empty arraylist if not got element
        }


        ArrayList<Integer> arr2 = new ArrayList<>();  //new arraylist to store new elements

        if(arr.get(idx)==target){              // if element got add the index in arr2
            arr2.add(idx);
           
        }
        ArrayList<Integer> smallansw = recursion(arr,target,idx+1);

        arr2.addAll(smallansw);
        return arr2;

    }
    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        ArrayList<Integer> arr = new ArrayList<>();
       
        arr.add(9);
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(2);

        System.out.println("target value");
        int target=sc.nextInt();

        arraylist a = new arraylist();
        System.out.println(a.recursion(arr,target,0));


    }
    
}


