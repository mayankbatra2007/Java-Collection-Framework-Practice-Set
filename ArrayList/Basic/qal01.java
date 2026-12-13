package ArrayList.Basic;
import java.util.*;
public class qal01 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int n = 10;
        for(int i = 0; i < n; i++){
            int num = sc.nextInt();
            list.add(num);
        }
        System.out.println(list);
        sc.close();
    }
}
// Create an ArrayList and insert 10 integers.