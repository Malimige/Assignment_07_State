import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        GameCharacter character = new GameCharacter("Hero");

        while (!(character.getState() instanceof MasterState)) {

            System.out.println("\n" + character.getStatus());
            System.out.println("Available actions: train | meditate | fight");
            System.out.print("> ");

            String input = scanner.nextLine().toLowerCase();

            switch (input) {
                case "train":
                    character.train();
                    break;
                case "meditate":
                    character.meditate();
                    break;
                case "fight":
                    character.fight();
                    break;
                default:
                    System.out.println("Invalid action.");
            }
        }

        System.out.println("\nGAME OVER. You are a Master!");
        scanner.close();
    }
}
