package TextRpg;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Player player = new Player("Герой", 20, 5, 3);
        Game game = new Game(player);
        game.start();
    }
}