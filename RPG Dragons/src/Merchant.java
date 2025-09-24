public class Merchant {
    public void sellPotion(Player player) {
        if (player.getGold() >= 10) {
            player.setGold(player.getGold() - 10);
            player.setPotions(player.getPotions() + 1);
            System.out.println("Вы купили зелье здоровья.");
        } else {
            System.out.println("У вас недостаточно золота для покупки.");
        }
    }

    public void greetings() {
        System.out.println("Здравствуйте, путник! Хотите купить зелье здоровья?\nЦена: 10 золотых.\n1. Купить\n2. Покинуть магазин");
    }
}