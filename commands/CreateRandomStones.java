package commands;

public class CreateRandomStones implements Command {
	
    @Override
    public String getDesc() {
        return "Створює обрану кількість випадкових каменів";
    }

    @Override
    public void execute(String params) {
        System.out.println("Створення обраної кількості випадкових каменів...");
    }
}
