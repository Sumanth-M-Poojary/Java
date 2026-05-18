import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class demo {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ArrayList<String>list=new ArrayList<>();
        int ch;
        do {
            System.out.println("\n----- MENU -----");
            System.out.println("Add");
            System.out.println("sort");
            System.out.println("replace");
            System.out.println("remove");
            System.out.println("display");
            System.out.println("Add element Between two element ");
            System.out.println("exit");
            System.out.println(" Enter YOur choice ");
            ch=sc.nextInt();

          switch(ch){
              case 1:
                  System.out.println("Enter the number of element ");
                  int n= sc.nextInt();
                  sc.nextLine();
                  for(int i=0;i<n;i++){
                      System.out.println("Enter element ");
                      String ele=sc.nextLine();
                      list.add(ele);
                      
                  }
                break;
              case 2:
                  Collections.sort(list);
                  System.out.println("Sorted Successfully ");
                  break;
              case 3:
                  System.out.println("Enter the index to replace ");
                  int r=sc.nextInt();
                  sc.nextLine();
                  
                  System.out.println("Enter the element ");
                  String ele=sc.nextLine();
                  
                  list.set(r, ele);
                  break;
              case 4:
                  System.out.println("Enter the element to remove ");
                  String rm=sc.nextLine();
                  
                  list.remove(rm);
                  break;
              case 5:
                  System.out.println(list);
                  
                     
          }
        } while (ch!=7);
    }
}