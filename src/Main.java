import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        var actions = new Actions();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa un nombre de usuario: ");
        String username = scanner.nextLine(); // read all line of text

        var response = actions.findUsers(username);

        scanner.close();

        System.out.println(response);
    }
}