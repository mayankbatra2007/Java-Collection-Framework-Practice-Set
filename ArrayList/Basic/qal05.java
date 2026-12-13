package ArrayList.Basic;
import java.util.*;
import java.util.ArrayList;

public class qal05 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40));
        int min = Integer.MAX_VALUE;

        for(int num : list){
            if(num < min){
                min = num;
            }
        }
        System.out.println(min);
    }
}
// min ele