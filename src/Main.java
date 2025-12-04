import Model.Bouquet;
import command.*;
import menu.*;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        Bouquet bouquet = new Bouquet();

        Map<String, Command> commandMap = new HashMap<>();
        commandMap.put("addflower", new AddFlowerCommand(bouquet));
        commandMap.put("removeflower", new RemoveFlowerCommand(bouquet));
        commandMap.put("show", new ShowBouquetCommand(bouquet));
        commandMap.put("save", new SaveBouquetCommand(bouquet));
        commandMap.put("load", new LoadBouquetCommand(bouquet));

        FlowersMenu flowersMenu = new FlowersMenu(commandMap);
        AccessoriesMenu accessoriesMenu = new AccessoriesMenu();
        FileMenu fileMenu = new FileMenu(commandMap);


        MainMenu mainMenu = new MainMenu(commandMap, flowersMenu, accessoriesMenu, fileMenu);

        mainMenu.run();
    }
}
