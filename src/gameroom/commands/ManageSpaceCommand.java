package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;

public class ManageSpaceCommand implements Command {

    @Override
    public void execute(GameRoomLogic logic, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- [Підменю] Управління простором ---");
            System.out.println("1. Додати місце зберігання (Ящик, Полиця...)");
            System.out.println("2. Перемістити іграшку");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть дію: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("\n... (Заглушка) Тут буде логіка додавання місця зберігання...");
                    break;
                case "2":
                    System.out.println("\n... (Заглушка) Тут буде логіка переміщення іграшки...");
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір, спробуйте ще раз.");
            }
        }
    }

    @Override
    public String getDescription() {
        return "2. Управління простором";
    }
}