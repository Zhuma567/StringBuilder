import java.util.Scanner;
public class Task7 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String sentence = input.nextLine();

        StringBuilder text = new StringBuilder(sentence);

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) == ' ') {
                text.deleteCharAt(i);
                i--;
            }
        }

        System.out.println("Result: " + text);

        input.close();
    }
}
