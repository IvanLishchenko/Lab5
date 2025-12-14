package commands;

public class ShowAllNecklaces implements Command {
	
    @Override
    public String getDesc() {
        return "виводить список створених намист";
    }

    @Override
    public void execute(String params) {
        System.out.println("Виведення списку намист...");
    }
}
