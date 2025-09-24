import java.util.Random;
import java.util.Scanner;

public class GameWorld {
    private final Player player;
    private final Merchant merchant;

    public GameWorld(Player player) {
        this.player = player;
        this.merchant = new Merchant();
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Куда вы хотите пойти?");
            System.out.println("1. К торговцу\n2. В тёмный лес\n3. На выход");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    visitMerchant();
                    break;
                case 2:
                    fightMonster();
                    break;
                case 3:
                    System.out.println("До свидания!");
                    return;
                default:
                    System.out.println("Некорректный выбор.");
            }
        }
    }

    // Посещение торговца
    private void visitMerchant() {
        System.out.println("Вы пришли к торговцу.");
        merchant.greetings();
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        if (choice == 1) {
            player.buyPotion();
            merchant.sellPotion(player);
        }
    }

    // Битва с монстром
    private void fightMonster() {
        Random rand = new Random();
        Monster monster = rand.nextBoolean() ? new Goblin() : new Skeleton();
        System.out.println("Вы встретили " + monster.name + "! Начинается бой.");

        // Создаем новый поток для боя
        Thread battleThread = new Thread(() -> {
            try {
                // Главный цикл боя
                while (player.getHealth() > 0 && monster.getHealth() > 0) {
                    synchronized (player) {
                        // Состояние ожидания хода игрока
                        player.wait();

                        // Получаем последний выбранный ход игрока
                        int lastAction = player.getLastAction();

                        if (lastAction == 1) { // Атака
                            int playerAttack = player.attack();
                            monster.receiveDamage(playerAttack);

                            if (monster.getHealth() > 0) {
                                int monsterAttack = monster.attack();
                                player.receiveDamage(monsterAttack);
                            }
                        } else if (lastAction == 2) { // Использовать зелье
                            player.usePotion();
                        } else if (lastAction == 3) { // Побег
                            System.out.println("Вы сбежали.");
                            break;
                        }
                    }

                    // Небольшая задержка для анимации боя
                    Thread.sleep(500);
                }

                // Проверка результатов боя
                if (monster.getHealth() <= 0) {
                    player.setExperience(player.getExperience() + monster.getRewardExp());
                    player.setGold(player.getGold() + monster.getRewardGold());
                    player.levelUp();
                    System.out.println("Победа! Вы получили " + monster.getRewardExp() + " опыта и " + monster.getRewardGold() + " золота.");
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Запускаем поток боя
        battleThread.start();

        // Организация главного потока для принятия решений игрока
        Scanner scanner = new Scanner(System.in);
        while (battleThread.isAlive()) {
            System.out.println("Ваш ход:\n1. Атака\n2. Использовать зелье здоровья\n3. Бегство");
            int action = scanner.nextInt();

            // Устанавливаем последнее действие игрока
            synchronized (player) {
                player.setLastAction(action);
                player.notifyAll(); // уведомляем боевой поток о ходе игрока
            }
        }
    }
}