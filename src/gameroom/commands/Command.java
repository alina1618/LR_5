package gameroom.commands;

import gameroom.logic.GameRoomLogic;
import java.util.Scanner;

public interface Command {
    void execute(GameRoomLogic logic, Scanner scanner);

    String getDescription();
}