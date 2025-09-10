package TextRpg;

import java.util.Scanner;

public class Game {
    private Player player;
    private Scanner scanner;
    private final char[][] dungeonTemplate = {
            {'.', '.', 'E'},
            {'#', '.', 'E'},
            {'.', '#', 'X'},
    };

    private int playerX = 0;
    private int playerY = 0;

    public Game(Player player) {
        this.player = player;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("Добро пожаловать в подземелье! Ваша цель - найти выход 'X'");

        while (player.isAlive()) {
            printMap();
            System.out.println(player.getName() + " | Здоровье: " + player.getHealth() + " | Зелья: " + player.getPotionsCount());
            System.out.print("Ваше действие (w/a/s/d - двигаться, h - лечиться, q - выход): ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "w" -> movePlayer(-1, 0);
                case "a" -> movePlayer(0, -1);
                case "s" -> movePlayer(1, 0);
                case "d" -> movePlayer(0, 1);
                case "h" -> player.usePotion();
                case "q" -> {
                    System.out.println("Вы покинули подземелье");
                    return;
                }
                default -> System.out.println("Неверная команда");
            }
        }
        System.out.println("Игра окончена. Вы пали в бою");
    }

    private void movePlayer(int deltaY, int deltaX) {
        int newY = playerY + deltaY;
        int newX = playerX + deltaX;

        if (newY < 0 || newY >= dungeonTemplate.length || newX < 0 || newX >= dungeonTemplate[0].length) {
            System.out.println("Там граница мира. Вы не можете туда идти");
            return;
        }

        if (dungeonTemplate[newY][newX] == '#') {
            System.out.println("Там стена. Вы не можете туда идти");
            return;
        }

        playerX = newX;
        playerY = newY;

        checkForEvent(playerY, playerX);
    }

    private void checkForEvent(int y, int x) {
        if (dungeonTemplate[y][x] == 'E') {
            System.out.println("\nВы наткнулись на врага");
            Enemy currentEnemy = new Enemy("Гоблин");
            startCombat(currentEnemy);
            dungeonTemplate[y][x] = '.';
        } else if (dungeonTemplate[y][x] == 'X') {
            System.out.println("Поздравляем. Вы нашли выход и выбрались из подземелья");
            System.exit(0);
        }
    }

    private void startCombat(Enemy currentEnemy) {
        System.out.println("Бой начался");
        while (player.isAlive() && currentEnemy.isAlive()) {
            System.out.println("\n" + player);
            System.out.println(currentEnemy);
            System.out.print("Действие в бою (a - атака, h - лечиться, r - бежать): ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "a" -> {
                    player.attack(currentEnemy);
                    if (currentEnemy.isAlive()) {
                        currentEnemy.attack(player);
                    }
                }
                case "h" -> player.usePotion();
                case "r" -> {
                    System.out.println("Вы сбежали с поля боя");
                    return;
                }
                default -> System.out.println("Неверная команда");
            }
        }

        if (player.isAlive()) {
            System.out.println("Вы победили врага");
            player.gainExperience(10);
        }
    }

    private void printMap() {
        System.out.println("\n--- Карта Подземелья ---");
        for (int i = 0; i < dungeonTemplate.length; i++) {
            for (int j = 0; j < dungeonTemplate[i].length; j++) {
                if (i == playerY && j == playerX) {
                    System.out.print("P ");
                } else {
                    System.out.print(dungeonTemplate[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println("-----------------------");
    }
}