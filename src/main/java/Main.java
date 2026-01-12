import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ein Fremder betritt die Welt... Doch wie lautet sein Name? ");

        String name = scanner.nextLine();

        Monster monster = new Monster("Wolf");

        //zeigt player status

        Player player = new Player(name);
        System.out.println("Willkommen " + player.name);
        System.out.println("Level " + player.level);
        System.out.println("HP " + player.hp);
        System.out.println("Gold " + player.gold);

        //auswahl menu
        boolean running = true;

        while (running) {
            System.out.println(("1) Status"));
            System.out.println(("2) Monster angreifen"));
            System.out.println(("3) Heilen"));
            System.out.println(("4) Beenden"));
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Falsche eingabe");
            }

        }

    }
}
