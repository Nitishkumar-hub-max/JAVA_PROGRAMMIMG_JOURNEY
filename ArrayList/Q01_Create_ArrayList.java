
package ArrayList;

import java.util.ArrayList;

public class Q01_Create_ArrayList {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        System.out.println("Size: " + list.size());

        list.set(1, 60);

        System.out.println(list);
    }
}
