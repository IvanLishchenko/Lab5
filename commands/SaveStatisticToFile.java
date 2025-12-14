package commands;

public class SaveStatisticToFile implements Command {
	
    @Override
    public String getDesc() {
        return "Зберігає статистику в файл";
    }

    @Override
    public void execute(String params) {
        System.out.println("Збереження статистики...");
    }
}
