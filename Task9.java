import java.util.Scanner;
public class Task9 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StringBuilder text = new StringBuilder("Hello");

        int choice;

        do {

            System.out.println("\n===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");

            System.out.print("Choose option: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter text: ");
                    String addText = input.nextLine();

                    text.append(addText);
                    break;

                case 2:
                    System.out.print("Enter position: ");
                    int position = input.nextInt();
                    input.nextLine();

                    if (position >= 0 && position <= text.length()) {

                        System.out.print("Enter text: ");
                        String insertText = input.nextLine();

                        text.insert(position, insertText);

                    } else {
                        System.out.println("Invalid position!");
                    }
                    break;

                case 3:
                    System.out.print("Enter index: ");
                    int index = input.nextInt();

                    if (index >= 0 && index < text.length()) {
                        text.deleteCharAt(index);
                    } else {
                        System.out.println("Invalid index!");
                    }
                    break;

                case 4:
                    text.reverse();
                    System.out.println("Text reversed!");
                    break;

                case 5:
                    System.out.println("Current text: " + text);
                    break;

                case 6:
                    System.out.println("Exiting editor...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }

        } while (choice != 6);

        input.close();
    }
}
