package commands;

public class PrintStatisticFromFile implements Command {
	
    @Override
    public String getDesc() {
        return "Виводить статистику з файлу";
    }

    @Override
    public void execute(String params) {
        System.out.println("Вивід статистики записаної у файл...");
    }
}
