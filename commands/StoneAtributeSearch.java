package commands;

public class StoneAtributeSearch implements Command {
	
    @Override
    public String getDesc() {
        return "Шукає каміння за обраним параметром";
    }

    @Override
    public void execute(String params) {
        System.out.println("Пошук каміння за параметром...");
    }
}
