package prototypepatternsolution;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //Prototype Pattern
        //It is a design pattern that allows us to create new objects by copying existing objects.

        long start = System.currentTimeMillis();
        GameBotCharacter gbc1 = new GameBotCharacter("Vishal", 100, 30, new ArrayList<>(List.of("Rifle")));
        GameBotCharacter gbc2 = gbc1.createClone();
        gbc2.setName("Priyanka");
        GameBotCharacter gbc3 = gbc1.createClone();
        GameBotCharacter gbc4 = gbc1.createClone();
        GameBotCharacter gbc5 = gbc1.createClone();
        gbc5.getWeapons().add("Sniper");




        long end = System.currentTimeMillis();
        System.out.println("TimeTaken: " + (end - start));

        System.out.println(gbc1);
        System.out.println(gbc2);
        System.out.println(gbc3);
        System.out.println(gbc4);
        System.out.println(gbc5);
    }
}
