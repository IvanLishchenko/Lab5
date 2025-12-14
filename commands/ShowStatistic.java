package commands;

public class ShowStatistic implements Command {
	
    @Override
    public String getDesc() {
        return "Виводить статистику";
    }

    @Override
    public void execute(String params) {
        System.out.println("Вивід статистики...");
    }
}
