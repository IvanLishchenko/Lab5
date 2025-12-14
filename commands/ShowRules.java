package commands;

public class ShowRules implements Command {
	
    @Override
    public String getDesc() {
        return "Виводить перелік усіх варіантів каменів табличкою з їх можливими характеристики, властивостивостями та обмеженнями";
    }

    @Override
    public void execute(String params) {
        System.out.println("Вивід таблиці...");
    }
}
