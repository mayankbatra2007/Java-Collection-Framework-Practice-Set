package ArrayList.LogicBuilding;

import java.util.ArrayList;
import java.util.Arrays;

public class qal01 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

        int s = 0;
        int e = list.size()-1;

        while(s <= e){
            int start = list.get(s);
            int end = list.get(e);
            list.set(e, start);
            list.set(s, end);
            s++;
            e--;
        }
        System.out.println(list);
    }
}
// rev an arraylist