import java.util.Scanner;

public class Main3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть слова або речення: ");
        String text = scanner.nextLine();

        String[] words = text.split(" ");

        String shortest = words[0];
        String longest = words[0];

        for (int i = 1; i < words.length; i++) {

            if (words[i].length() < shortest.length()) {
                shortest = words[i];
            }

            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println("Найкоротше слово: " + shortest +
                " (" + shortest.length() + " символів)");

        System.out.println("Найдовше слово: " + longest +
                " (" + longest.length() + " символів)");

        scanner.close();
    }
}
