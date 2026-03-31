import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SpamDetector detector = new SpamDetector();

        System.out.println("Spam Email Detection System");
        System.out.println("Type 'exit' to quit\n");

        while (true) {
            System.out.print("Enter email text: ");
            String input = sc.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String result = detector.predict(input);
            System.out.println("Result: " + result + "\n");
        }

        sc.close();
    }
}