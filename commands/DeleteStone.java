package commands;

public class DeleteStone implements Command {
	
    @Override
    public String getDesc() {
        return "Видаляє камінь";
    }

    @Override
    public void execute(String params) {
        System.out.println("Видалення каменя...");
    }
}
