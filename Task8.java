import java.util.Scanner;
public class Task8 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter text: ");
        String textInput = input.nextLine();

        StringBuilder text = new StringBuilder(textInput);

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= '0' && ch <= '9') {
                text.setCharAt(i, '*');
            }
        }

        System.out.println("Result: " + text);

        input.close();
    }
}
