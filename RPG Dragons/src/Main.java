import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите ваше имя:");
        String name = scanner.nextLine();
        Player player = new Player(name, 100, 15, 15);
        GameWorld game = new GameWorld(player);
        game.startGame();
    }
}