package commands;

public class StoneValueSort implements Command {
	
    @Override
    public String getDesc() {
        return "Сортує каміння за цінністю";
    }

    @Override
    public void execute(String params) {
        System.out.println("Сортировка каміння...");
    }
}