package org.example;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Game game = Game.getInstance();
        System.out.println(game.getDifficulty());

        Character c1 = CharacterFactory.createCharacter("warrior");
        Character c2 = CharacterFactory.createCharacter("mage");

        c1.attack();
        c2.attack();
    }
}