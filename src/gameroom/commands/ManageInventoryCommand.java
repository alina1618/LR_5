package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;

public class ManageInventoryCommand implements Command {

    @Override
    public void execute(GameRoomLogic logic, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- [Підменю] Управління інвентарем ---");
            System.out.println("1. Додати нову іграшку");
            System.out.println("2. Оновити стан іграшки");
            System.out.println("3. Списати (видалити) іграшку");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть дію: ");

            // Зчитуємо вибір для цього підменю
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("\n... (Заглушка) Тут буде логіка додавання іграшки...");
                    break;
                case "2":
                    System.out.println("\n... (Заглушка) Тут буде логіка оновлення стану...");
                    break;
                case "3":
                    System.out.println("\n... (Заглушка) Тут буде логіка списання іграшки...");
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
        return "1. Управління інвентарем";
    }
}