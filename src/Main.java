import java.util.Random;
import java.util.Scanner;

public class Main {

    enum Command {
        NUMBER,
        RESULT,
        INVALID
    }

    private static Command parseInput(String input) {
        if (input.equalsIgnoreCase("Результат")) {
            return Command.RESULT;
        }
        try {
            Integer.parseInt(input);
            return Command.NUMBER;
        } catch (NumberFormatException e) {
            return Command.INVALID;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int bestScore = Integer.MAX_VALUE;

        System.out.println("Игра началась! Угадай число от 1 до 100");

        boolean play = true;

        while (play) {
            int randomNum = random.nextInt(1,101);
            int attempts = 0;

            System.out.println("Я загадал число. Введи свое число или команду Результат");

            boolean guessed = false;
            while (!guessed) {
                String input = scanner.nextLine();
                Command command = parseInput(input);

                switch (command) {
                    case RESULT:
                        System.out.println("Текущие попытки: " + attempts);
                        if (bestScore == Integer.MAX_VALUE) {
                            System.out.println("Лучшая игра: пока нет данных");
                        } else {
                            System.out.println("Лучшая игра: " + bestScore);
                        }
                        System.out.println("Введи свое число, игра продолжается!");
                        break;

                    case NUMBER:
                        int myNumber = Integer.parseInt(input);
                        attempts++;

                        if (myNumber < randomNum) {
                            System.out.println("Я сам в шоке, но, загаданное число больше, брат");
                        } else if (myNumber > randomNum) {
                            System.out.println("Не ожидал от тебя такого. Загаданное число меньше, брат");
                        } else {
                            System.out.println("Брат, ты угадал!");
                            System.out.println("Число: " + randomNum);
                            System.out.println("Попытки: " + attempts);

                            if (attempts < bestScore) {
                                bestScore = attempts;
                            }

                            System.out.println("Лучшая игра: " + bestScore);
                            guessed = true; // выходим из внутреннего цикла
                        }
                        break;

                    case INVALID:
                        System.out.println("Введи число или команду Результат");
                        break;
                }
            }
            System.out.println("Сыграем ещё? (да/нет)");
            String answer = scanner.nextLine();
            if (!answer.equalsIgnoreCase("да")) {
                play = false;
            }
        }
        System.out.println("Спасибо за игру!");
    }
}