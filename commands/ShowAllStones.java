package commands;

public class ShowAllStones implements Command {
	
    @Override
    public String getDesc() {
        return "Виводить усі створені камні";
    }

    @Override
    public void execute(String params) {
        System.out.println("Вивід таблиці створених каменів...");
    }
}
