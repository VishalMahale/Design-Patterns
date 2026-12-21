package prototypeproblem;


import java.util.ArrayList;

public class GameBotCharacter {

    String name;
    int health;
    int attackPower;
    ArrayList<String> weapons;

    GameBotCharacter(String name, int health,int attackPower, ArrayList<String> weapons){
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.weapons = weapons;
        System.out.println("Loading Animations VFX.");
        System.out.println("Taking time to create your customized character.");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
