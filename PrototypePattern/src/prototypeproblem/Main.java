package prototypeproblem;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        long start = System.currentTimeMillis();
        GameBotCharacter gbc1 = new GameBotCharacter("Vishal", 100, 30, new ArrayList<>(List.of("Rifle")));
        GameBotCharacter gbc2 = new GameBotCharacter("Priyanka", 100, 30, new ArrayList<>(List.of("Rifle")));
        GameBotCharacter gbc3 = new GameBotCharacter("Soham", 100, 30, new ArrayList<>(List.of("Rifle")));
        GameBotCharacter gbc4 = new GameBotCharacter("Garima", 100, 30, new ArrayList<>(List.of("Rifle")));
        GameBotCharacter gbc5 = new GameBotCharacter("Neeraj", 100, 30, new ArrayList<>(List.of("Rifle")));
        long end = System.currentTimeMillis();
        System.out.println("TimeTaken: " + (end - start));

    }
}