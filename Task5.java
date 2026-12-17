import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter word: ");
        String word = input.nextLine();

        StringBuilder text = new StringBuilder(word);

        System.out.println("Original: " + word);

        text.reverse();

        System.out.println("Reversed: " + text);

        input.close();
    }
}

