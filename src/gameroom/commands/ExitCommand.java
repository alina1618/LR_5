package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;

// Команда для виходу
public class ExitCommand implements Command {

    @Override
    public void execute(GameRoomLogic logic, Scanner scanner) {
    }

    @Override
    public String getDescription() {
        return "0. Вихід з програми";
    }
}