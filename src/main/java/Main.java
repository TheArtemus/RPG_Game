import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ein Fremder betritt die Welt... Doch wie lautet sein Name?");
                String name = scanner.nextLine();

        Player player = new Player("Artem");

        System.out.println("Willkommen " + player.name);
        System.out.println("Level " + player.level);
        System.out.println("HP " + player.hp);
        System.out.println("Gold " + player.gold);



    }
}
