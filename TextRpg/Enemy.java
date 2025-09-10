package TextRpg;

import java.util.Random;

public class Enemy extends GameCharacter{

    public Enemy(String name, int health, int attackPower){
        super(name, health, attackPower);
    }

    public Enemy(String name){
        super(name, (int)(Math.random() * 6) + 10, (int)(Math.random() * 3) + 3);
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println(this.name + " атакует " + target.getName() + " на " + this.attackPower + " урона");
        target.takeDamage(this.attackPower);
    }
}
