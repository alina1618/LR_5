package gameroom.menu;

import gameroom.commands.*;
import gameroom.logic.GameRoomLogic;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

// Клас-"Викликач" (Invoker)
public class ConsoleMenu {
    private final Map<Integer, Command> commands;
    private final GameRoomLogic logic;
    private final Scanner scanner;

    public ConsoleMenu(GameRoomLogic logic, Scanner scanner) {
        this.logic = logic;
        this.scanner = scanner;
        this.commands = new LinkedHashMap<>();

        // Реєструємо всі наші команди-заглушки
        commands.put(1, new ManageInventoryCommand());
        commands.put(2, new ManageSpaceCommand());
        commands.put(3, new SearchReportCommand());
        commands.put(4, new ShowBudgetCommand());
        commands.put(0, new ExitCommand());
    }

    // Головний цикл програми
    public void run() {
        boolean running = true;
        System.out.println("\n*** Запуск 'кістяка' програми... ***");

        while (running) {
            System.out.println("\n===== ГОЛОВНЕ МЕНЮ =====");
            printMenu();
            System.out.print("Оберіть дію: ");

            try {
                String input = scanner.nextLine();
                int choice = Integer.parseInt(input);

                Command command = commands.get(choice);
                if (command != null) {
                    if (command instanceof ExitCommand) {
                        running = false; // Зупиняємо цикл
                    }
                    // Викликаємо execute() обраної команди
                    command.execute(logic, scanner);
                } else {
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            } catch (Exception e) {
                System.out.println("Некоректне введення. Введіть число.");
            }
        }
    }

    // Друк меню
    private void printMenu() {
        for (Map.Entry<Integer, Command> entry : commands.entrySet()) {
            System.out.println(entry.getValue().getDescription());
        }
    }
}