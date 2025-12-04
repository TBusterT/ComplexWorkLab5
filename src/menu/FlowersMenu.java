package menu;

import command.Command;

import java.util.Map;
import java.util.Scanner;

public class FlowersMenu {

    private final Map<String, Command> commands;

    public FlowersMenu(Map<String, Command> commands) {
        this.commands = commands;
    }

    public void show() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Flowers Menu ---");
            System.out.println("1 - Add flower");
            System.out.println("2 - Remove flower");
            System.out.println("3 - Show bouquet");
            System.out.println("0 - Back");
            System.out.print("> ");

            switch (sc.nextLine().trim()) {
                case "1": commands.get("addflower").execute(new String[]{"addflower"}); break;
                case "2": commands.get("removeflower").execute(new String[]{"removeflower"}); break;
                case "3": commands.get("show").execute(new String[]{"show"}); break;
                case "0": return;
                default: System.out.println("Unknown option.");
            }
        }
    }
}
