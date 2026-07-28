import java.util.*;
public class sorting {

    public void sort(){

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(1000);
        arr.add(1);
        arr.add(100);
        arr.add(10);

        for(int i=0;i<arr.size();i++){
            for(int j=i+1;j<arr.size();j++){
                if(arr.get(i)>arr.get(j)){
                    int temp;
                    temp= arr.get(i);
                    arr.set(i,arr.get(j));
                    arr.set(j,temp);

                }
            }
        }
        System.out.println(arr);
    }
    public static void main(String[] args) {
        sorting obj = new sorting();
        obj.sort();
        
    }
}
