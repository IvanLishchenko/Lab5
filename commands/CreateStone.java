package commands;

public class CreateStone implements Command {
	
    @Override
    public String getDesc() {
        return "Створює камінь";
    }

    @Override
    public void execute(String params) {
        System.out.println("Створення каменя...");
    }
}