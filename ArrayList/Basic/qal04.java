package ArrayList.Basic;
import java.util.*;
public class qal04 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30));

        int max = Integer.MIN_VALUE;
        for(int num : list){
            if(num > max){
                max = num;
            }
        }
        System.out.println(max);
    }
}
// max ele