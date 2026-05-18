import java.util.Scanner;

public class pga4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        String[] words = str.split(" ");

        // Swapped string
        System.out.print("Swapped string: ");

        for (String word : words) {

            if (word.length() % 2 == 0) {

                for (int i = 0; i < word.length(); i += 2) {

                    System.out.print(word.charAt(i + 1));
                    System.out.print(word.charAt(i));
                }
            }
        }

        System.out.println();

        // Toggled string
        System.out.print("Toggled string: ");

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (Character.isUpperCase(ch))
                System.out.print(Character.toLowerCase(ch));

            else if (Character.isLowerCase(ch))
                System.out.print(Character.toUpperCase(ch));

            else
                System.out.print(ch);
        }

        sc.close();
    }
}