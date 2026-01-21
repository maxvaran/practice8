import java.util.Scanner;

public class Main4 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть текст: ");
        String text = scanner.nextLine();

        text = text.trim();

        String[] words = text.split(" ");

        String result = words[0].toLowerCase();

        for (int i = 1; i < words.length; i++) {
            String word = words[i].toLowerCase();
            result += word.substring(0, 1).toUpperCase() + word.substring(1);
        }

        System.out.println("camelCase: " + result);

        scanner.close();
    }
}
