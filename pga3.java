

import java.util.*;

public class pga3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n----- MENU -----");
            System.out.println("1. Add Elements");
            System.out.println("2. Sort Elements");
            System.out.println("3. Replace Element");
            System.out.println("4. Remove Element");
            System.out.println("5. Display Elements");
            System.out.println("6. Add Element Between Two Elements");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

               case 1:
                System.out.print("Enter number of elements to add: ");
                int n = sc.nextInt();
                sc.nextLine();

                for (int i = 0; i < n; i++) {
                    System.out.print("Enter element " + (i + 1) + ": "); 
                    String ele=sc.nextLine();
                      list.add(ele);
                }

                break;

                case 2:
                    Collections.sort(list);
                    System.out.println("Elements Sorted");
                    break;

              case 3:
                    System.out.print("Enter index to replace: ");
                    int r = sc.nextInt();
                    sc.nextLine();
  
                    System.out.print("Enter new element: ");
                    String newEle = sc.nextLine();

                    list.set(r, newEle);
                    break;

                case 4:
                    System.out.print("Enter element to remove: ");
                    String rem = sc.nextLine();

                    list.remove(rem);
                    break;

                case 5:
                    System.out.println("ArrayList Elements:");
                    System.out.println(list);
                    break;

                case 6:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter element: ");
                    String item = sc.nextLine();

                    list.add(pos, item);
                    break;

                case 7:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);

        sc.close();
    }
}