package TextRpg;

public class Player extends GameCharacter{
    int potionsCount;
    int level;
    int experience;
    int MAX_HEALTH;

    Player(String name, int health, int attackPower, int potionsCount){
        super(name, health, attackPower);
        this.potionsCount = potionsCount;
        this.level = 1;
        this.experience = 0;
        this.MAX_HEALTH = health;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println(this.name + " атакует " + target.getName() + " на " + this.attackPower + " урона");
        target.takeDamage(this.attackPower);
    }

    public void gainExperience(int exp){
        this.experience += exp;
        System.out.println(this.name + " получает " + exp + " опыта");
        if(this.experience >= 10){
            levelUp();
            this.experience = 0;
        }
    }

    public void levelUp(){
        this.level += 1;
        this.attackPower += 5;
        System.out.println(this.name + " достиг " + this.level + " уровня. Сила атаки увеличена");
    }

    public void usePotion(){
        if (potionsCount > 0) {
            this.health += 15;
            if (this.health > MAX_HEALTH) {
                this.health = MAX_HEALTH;
            }
            this.potionsCount--;
            System.out.println("Вы использовали зелье. Ваше здоровье: " + this.health);
        } else {
            System.out.println("У вас нет зелий");
        }
    }

    public int getPotionsCount() {
        return potionsCount;
    }
}
