package ArrayList.Basic;

import java.util.ArrayList;

public class qal03 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);

        int sum  = 0;
        for(int i = 0; i < list.size(); i++){
            sum += list.get(i);
        }
        System.out.println(sum);
    }
}// sum of all eles
