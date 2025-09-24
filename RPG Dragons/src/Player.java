public class Player extends Character {
    private int potions;// количество зелий
    private int lastAction; // последняя выбранная игроком команда

    public Player(String name, int health, int strength, int agility) {
        super(name, health, strength, agility);
        this.potions = 0;
        this.lastAction = 0; // начальное значение действия
    }

    // геттеры и сеттеры для количества зелий
    public int getPotions() { return potions; }
    public void setPotions(int p) { potions = p; }

    // покупаем зелье восстановления здоровья
    public void buyPotion() {
        if (getGold() >= 10) {
            setGold(getGold() - 10);
            setPotions(getPotions() + 1);
            System.out.println("Вы купили зелье здоровья.");
        } else {
            System.out.println("У вас недостаточно золота для покупки.");
        }
    }

    // восстановление здоровья зельем
    public void usePotion() {
        if (getPotions() > 0) {
            setPotions(getPotions() - 1);
            setHealth(getHealth() + 20);
            System.out.println("Восстановлено здоровье.");
        } else {
            System.out.println("Нет зелий здоровья.");
        }
    }

    // повышение уровня при накоплении опыта
    public void levelUp() {
        if (experience >= 100) {
            experience -= 100;
            strength += 5;
            agility += 5;
            health += 10;
            System.out.println("Вы повысили уровень!");
        }
    }

    public int getLastAction() {
        return lastAction;
    }

    public void setLastAction(int action) {
        lastAction = action;
    }
}