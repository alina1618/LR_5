package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;

public class SearchReportCommand implements Command {

    @Override
    public void execute(GameRoomLogic logic, Scanner scanner) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- [Підменю] Пошук та звітність ---");
            System.out.println("1. Показати всі іграшки (з сортуванням)");
            System.out.println("2. Розширений пошук за параметрами");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Оберіть дію: ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("\n... (Заглушка) Тут буде логіка сортування і виводу...");
                    break;
                case "2":
                    System.out.println("\n... (Заглушка) Тут буде логіка розширеного пошуку...");
                    break;
                case "0":
                    running = false; // Виходимо з підменю
                    break;
                default:
                    System.out.println("Невірний вибір, спробуйте ще раз.");
            }
        }
    }

    @Override
    public String getDescription() {
        return "3. Пошук та звітність";
    }
}