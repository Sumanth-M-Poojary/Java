/*Find the second maximum and second minimum in a set of numbers using auto Boxing and unboxing. */
import java.util.*;
 /* Find second minimum and second maximum
   using Auto Boxing and Unboxing */

import java.util.*;

public class Pga2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter elements:");

        // Auto-boxing
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        Collections.sort(list);

        try {
            System.out.println("Second minimum: " + list.get(1));
            System.out.println("Second maximum: " + list.get(n - 2));
        }
        catch (Exception e) {
            System.out.println("Array too small");
        }

        sc.close();
    }
}