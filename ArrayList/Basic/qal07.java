package ArrayList.Basic;

import java.util.ArrayList;
import java.util.Arrays;

public class qal07 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

        int idx = 2;
        int newval = 34;

        for(int i = 0; i < list.size(); i++){
            if(idx == i){
                list.set(idx, newval);
                break;
            }
        }
        System.out.println(list);
    }
}
// update val at index