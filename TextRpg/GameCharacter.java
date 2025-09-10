package TextRpg;

public abstract class GameCharacter {
    protected String name;
    protected int health;
    protected int attackPower;

    GameCharacter(String name, int health, int attackPower){
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void takeDamage(int damage){
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    public boolean isAlive(){
        return this.health > 0;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public abstract void attack(GameCharacter target);

    @Override
    public String toString(){
        return this.name + " is " + this.health + " health";
    }
}
