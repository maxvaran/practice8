import java.util.Scanner;

public class Main5 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] bannedWords = {"дурень", "ідіот","тупий"};

        System.out.print("Введіть текст: ");
        String text = scanner.nextLine();

        text = text.toLowerCase();

        for (int i = 0; i < bannedWords.length; i++) {
            text = text.replace(bannedWords[i], "****");
        }

        System.out.println("Результат:");
        System.out.println(text);

        scanner.close();
    }
}
