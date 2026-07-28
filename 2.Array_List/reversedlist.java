import java.util.ArrayList;

public class reversedlist {

    public void reverseList() {

        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(1);
        arr.add(4);
        arr.add(3);
        arr.add(2);

        int i = 0;
        int j = arr.size() - 1;

        while (i < j) {
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);

            i++;
            j--;
        }

        System.out.println(arr);
    }

    public static void main(String[] args) {
        reversedlist obj = new reversedlist();
        obj.reverseList();
    }
}