package main_pack;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

import commands.Command;

import commands.ShowRules;
import commands.CreateStone;
import commands.CreateRandomStones;
import commands.DeleteStone;
import commands.ShowAllStones;
import commands.StoneValueSort;
import commands.StoneAtributeSearch;

import commands.CreateNecklace;
import commands.DeleteNecklace;
import commands.ShowAllNecklaces;
import commands.NecklaceValueSort;

import commands.ShowStatistic;
import commands.SaveStatisticToFile;
import commands.PrintStatisticFromFile;


public class Menu {
    private Map<String, Command> commands = new LinkedHashMap<>();

    public Menu() {

    	commands.put("add", new CreateStone());
    	commands.put("addrand", new CreateRandomStones());
    	commands.put("del", new DeleteStone());
    	commands.put("list", new ShowAllStones());
    	commands.put("sort", new StoneValueSort());
    	commands.put("find", new StoneAtributeSearch());

    	commands.put("nadd", new CreateNecklace());
    	commands.put("ndel", new DeleteNecklace());
    	commands.put("nlist", new ShowAllNecklaces());
    	commands.put("nsort", new NecklaceValueSort());

    	commands.put("stat", new ShowStatistic());
    	commands.put("save", new SaveStatisticToFile());
    	commands.put("load", new PrintStatisticFromFile());

    	commands.put("rules", new ShowRules());
    }

    private void help() {
        System.out.println("Доступні команди:");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue().getDesc());
        }
        System.out.println("help - показати цю довідку");
        System.out.println("exit - вихід з програми");
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        help();

        while (true) {
            System.out.print("\nВведіть команду: ");
            String input = sc.nextLine().trim();
            if (input.equals("exit")) break;
            if (input.equals("help")) {
                help();
                continue;
            }

            String[] parts = input.split(" ", 2);
            String cmdKey = parts[0];
            String params = parts.length > 1 ? parts[1] : "";

            Command cmd = commands.get(cmdKey);
            if (cmd != null) {
                cmd.execute(params);
            } else {
                System.out.println("❌ Невідома команда. Введіть 'help' для списку.");
            }
        }
        System.out.println("Вихід з програми...");
    }
}

