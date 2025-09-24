public abstract class Monster extends Character {
    protected int rewardExp; // награда опытом
    protected int rewardGold; // награда золотом

    public Monster(String name, int health, int strength, int agility, int rewardExp, int rewardGold) {
        super(name, health, strength, agility);
        this.rewardExp = rewardExp;
        this.rewardGold = rewardGold;
    }

    // награды после победы над монстром
    public int getRewardExp() { return rewardExp; }
    public int getRewardGold() { return rewardGold; }
}