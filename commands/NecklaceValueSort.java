package commands;

public class NecklaceValueSort implements Command {
	
    @Override
    public String getDesc() {
        return "Сортує намиста за ціною";
    }

    @Override
    public void execute(String params) {
        System.out.println("Сортування намист...");
    }
}
