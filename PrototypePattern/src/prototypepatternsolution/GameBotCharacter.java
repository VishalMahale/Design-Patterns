package prototypepatternsolution;

import java.util.ArrayList;

public class GameBotCharacter implements CustomizedClone<GameBotCharacter>{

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

    private GameBotCharacter(GameBotCharacter gbc){
        this.name = gbc.name;
        this.health = gbc.health;
        this.attackPower = gbc.attackPower;
        this.weapons = new ArrayList<>(gbc.weapons);
    }

    //Shallow Copy vs Deep Copy
    //In a Shallow Copy, immutable fields like String or int are copied normally, but mutable objects are still shared between the original and copied object.
    //In a Deep Copy, even the mutable objects are copied separately, so changes in one object do not affect the other.
    //In this example, we can see that name, health and attackPower are immutable fields
    //But, weapons is a mutable field.
    //if we do, this.weapons = new ArrayList<>(gbc.weapons); then we are creating a deep copy.
    //if we do, this.weapons = gbc.weapons; then we are creating a shallow copy.
    //Shallow Copy: If we change fields of original object or copied object, then immutable fields will change only in the object in which we have changed.
    //but mutable fields will change in both the objects.
    //Deep Copy: If we change fields of original object or copied object, then both immutable and mutable fields will change only in the object in which we have changed.

    @Override
    public String toString(){
        return "GameBotCharacter - name: " + name
                + " health: " + health + " attackPower: " + attackPower + " weapons: "
                + weapons;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeapons(ArrayList<String> weapons) {
        this.weapons = weapons;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public String getName() {
        return name;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public ArrayList<String> getWeapons() {
        return weapons;
    }

    @Override
    public GameBotCharacter createClone() {
        return new GameBotCharacter(this);
    }
}
