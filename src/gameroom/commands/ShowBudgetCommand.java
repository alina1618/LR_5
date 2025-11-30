package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;
public class ShowBudgetCommand implements Command {

    @Override
    public void execute(GameRoomLogic logic, Scanner scanner) {
        System.out.println("\n--- [Заглушка] Звіт по Бюджету ---");
        System.out.println("Загальний бюджет: 10000.00 UAH");
        System.out.println("Витрачено: 0.00 UAH");
        System.out.println("Залишок: 10000.00 UAH");
        System.out.println("(Це заглушка, реальний функціонал ще не реалізовано)");
    }

    @Override
    public String getDescription() {
        return "4. Показати бюджет";
    }
}