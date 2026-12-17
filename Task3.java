public class Task3 {
    public static void main(String[] args) {

        StringBuilder text =
                new StringBuilder("Hello beautiful world");

        text.delete(5, 16);

        System.out.println(text);
    }
}
