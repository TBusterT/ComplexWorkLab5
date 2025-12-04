package menu;

import java.util.Scanner;

public class AccessoriesMenu {

    public void show() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Accessories Menu ---");
            System.out.println("1 - Add accessory (TODO)");
            System.out.println("2 - Remove accessory (TODO)");
            System.out.println("3 - Show accessories (via bouquet)");
            System.out.println("0 - Back");
            System.out.print("> ");

            switch (sc.nextLine().trim()) {
                case "1": System.out.println("Add accessory not implemented yet"); break;
                case "2": System.out.println("Remove accessory not implemented yet"); break;
                case "3": System.out.println("Accessories shown inside show bouquet command"); break;
                case "0": return;
                default: System.out.println("Unknown option.");
            }
        }
    }
}
