import java.util.Random;

public abstract class Character {
    protected String name;
    protected int health;
    protected int strength;
    protected int agility;
    protected int experience;
    protected int gold;

    public Character(String name, int health, int strength, int agility) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.agility = agility;
        this.experience = 0;
        this.gold = 0;
    }

    // Геттеры и сеттеры
    public int getHealth() { return health; }
    public void setHealth(int h) { health = h; }
    public int getStrength() { return strength; }
    public int getAgility() { return agility; }
    public int getExperience() { return experience; }
    public void setExperience(int exp) { experience = exp; }
    public int getGold() { return gold; }
    public void setGold(int g) { gold = g; }

    // Атака
    public int attack() {
        Random random = new Random();
        int hitChance = random.nextInt(100);
        if (hitChance < getAgility() * 3) {
            // Обычная успешная атака
            return getStrength();
        } else {
            // В остальных случаях проверяем вероятность критического удара
            if (random.nextDouble() < 0.1) {
                return criticalHit(); // удваиваем урон при критическом ударе
            } else {
                return 0; // промах
            }
        }
    }


    // Получение урона
    public void receiveDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            System.out.println(name + " погиб.");
        }
    }

    // Критический удар
    public int criticalHit() {
        return strength * 2; // удвоенный урон при критическом попадании
    }
}