import java.time.YearMonth;

/** Координатор пошуку точного значення та значень у заданому інтервалі. */
public class BasicDataOperations {
    static final String PATH_TO_DATA_FILE = "list/YearMonth.data";
    static final String SORTED_FILE_PREFIX = "list/YearMonth.sorted";
    static final String SELECTION_FILE_PREFIX = "list/YearMonth.selection";
    public static void main(String[] args) {
        if (args.length != 2 && args.length != 3) {
            System.err.println("Використання: java BasicDataOperations <значення> <рік> [файл-даних]");
System.err.println("Приклад: java BasicDataOperations 2011-10 2020");
            System.exit(1);
            return;
        }
        YearMonth searched;
            int year;
            try {
                searched = YearMonth.parse(args[0]);
                year = Integer.parseInt(args[1]);
        } catch (RuntimeException exception) {
            System.err.println("Некоректні аргументи: " + exception.getMessage());
            System.exit(1);
            return;
        }

        String file = args.length == 3 ? args[2] : PATH_TO_DATA_FILE;
        try {
            YearMonth[] values = DataFileHandler.loadArrayFromFile(file);
            System.out.println("Точне значення для пошуку: " + searched);
            System.out.println("Завантажено значень: " + values.length);
            System.out.println("LIST");
            new BasicDataOperationsUsingList(searched, values).executeDataOperations(year);
            System.out.println("SET");
            new BasicDataOperationsUsingSet(searched, values).executeDataAnalysis();
            System.out.println("QUEUE");
            new BasicDataOperationsUsingQueue(searched, values).runDataProcessing();
        } catch (Exception exception) {
            System.err.println("Помилка обробки даних: " + exception.getMessage());
            System.exit(1);
        }
    }
}
