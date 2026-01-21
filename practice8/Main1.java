import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть фразу або речення: ");
        String text = scanner.nextLine();

        text = text.toLowerCase();

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        if (text.equals(reversed)) {
            System.out.println("Рядок є паліндромом");
        } else {
            System.out.println("Рядок НЕ є паліндромом");
        }

        scanner.close();
    }
}
