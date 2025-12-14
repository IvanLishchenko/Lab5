package commands;

public class CreateNecklace implements Command {
	
    @Override
    public String getDesc() {
        return "Відкриває меню створення намиста з створених каменів";
    }

    @Override
    public void execute(String params) {
        System.out.println("Меню створення намиста...");
    }
}
