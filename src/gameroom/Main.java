package gameroom;

import gameroom.logic.GameRoomLogic;
import gameroom.menu.ConsoleMenu;
import gameroom.model.GameRoom;

import java.util.Scanner;

// Точка входу в програму
public class Main {

    public static void main(String[] args) {

        // 1. Створюємо єдиний Scanner
        Scanner scanner = new Scanner(System.in);

        // 2. Створюємо порожні об'єкти
        GameRoom room = new GameRoom();
        GameRoomLogic logic = new GameRoomLogic(room);

        // 3. Створюємо і запускаємо меню
        ConsoleMenu menu = new ConsoleMenu(logic, scanner);
        menu.run();

        // 4. Закриваємо сканер
        scanner.close();
        System.out.println("Роботу 'кістяка' завершено.");
    }
}