package commands;

public class DeleteNecklace implements Command {
	
    @Override
    public String getDesc() {
        return "Видаляє створенне намисто повертаючи усі використані в ньому камені";
    }

    @Override
    public void execute(String params) {
        System.out.println("Видалення намиста...");
    }
}
