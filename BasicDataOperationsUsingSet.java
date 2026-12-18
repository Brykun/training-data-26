import java.time.YearMonth;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Клас BasicDataOperationsUsingSet реалізує операції з множиною LinkedHashSet
 * для YearMonth.
 *
 * <p>
 * Методи класу:
 * </p>
 * <ul>
 * <li>{@link #executeDataAnalysis()} - Запускає аналіз даних.</li>
 * <li>{@link #findInSet()} - Пошук значення в множині YearMonth.</li>
 * <li>{@link #locateMinMaxInSet()} - Знаходить мінімальне і максимальне
 * значення в множині.</li>
 * <li>{@link #analyzeDuplicates()} - Порівнює кількість вхідних значень і
 * елементів множини.</li>
 * </ul>
 */
public class BasicDataOperationsUsingSet {
    YearMonth valueToSearch;
    int sourceValueCount;
    Set<YearMonth> valueSet = new LinkedHashSet<>();

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray    Масив YearMonth
     */
    BasicDataOperationsUsingSet(YearMonth valueToSearch, YearMonth[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.sourceValueCount = valueArray.length;
        this.valueSet = new LinkedHashSet<>(Arrays.asList(valueArray));
    }

    /**
     * Запускає комплексний аналіз даних з використанням множини LinkedHashSet.
     *
     * Метод виконує пошук, визначення граничних значень і аналіз повторів у множині
     * YearMonth.
     */
    public void executeDataAnalysis() {
        findInSet();
        locateMinMaxInSet();
        analyzeDuplicates();

        // зберігаємо до файлу відсортовані унікальні значення з LinkedHashSet (без
        // повторів)
        YearMonth[] sortedSetValues = valueSet.stream()
                .sorted()
                .toArray(YearMonth[]::new);
        DataFileHandler.writeArrayToFile(sortedSetValues, BasicDataOperations.SORTED_FILE_PREFIX + ".set.data");
    }

    /**
     * Здійснює пошук конкретного значення в множині дати та часу.
     */
    private void findInSet() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в LinkedHashSet<YearMonth>";
        long timeStart = System.nanoTime();

        // У середньому це O(1) незалежно від кількості елементів.
        // anyMatch() перебирає елементи потоку до першого збігу.
        boolean elementExists = valueSet.stream()
                .anyMatch(value -> value.equals(valueToSearch));

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (elementExists) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в LinkedHashSet");
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в LinkedHashSet.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в множині YearMonth.
     */
    private void locateMinMaxInSet() {
        if (valueSet == null || valueSet.isEmpty()) {
            System.out.println("LinkedHashSet є пустим або не ініціалізованим.");
            return;
        }

        long timeStart = System.nanoTime();

        // LinkedHashSet розкладає елементи за хеш-кодами, а не за порядком дат, тому
        // найменша
        // і найбільша дати можуть лежати будь-де. Collections.min() і Collections.max()
        // обходять усю множину ітератором і порівнюють елементи через compareTo();
        // кожен виклик O(n).
        // min() і max() визначають граничні значення потоку.
        YearMonth minValue = valueSet.stream()
                .min(YearMonth::compareTo)
                .orElseThrow();

        YearMonth maxValue = valueSet.stream()
                .max(YearMonth::compareTo)
                .orElseThrow();

        PerformanceTracker.displayOperationTime(timeStart,
                "визначення мiнiмальної i максимальної дати в LinkedHashSet<YearMonth>");

        System.out.println("Найменше значення в LinkedHashSet: " + minValue);
        System.out.println("Найбільше значення в LinkedHashSet: " + maxValue);
    }

    /**
     * Порівнює кількість вхідних значень і елементів множини: різниця — це
     * відкинуті повтори.
     */
    private void analyzeDuplicates() {
        System.out.println("Кiлькiсть вхiдних значень: " + sourceValueCount);
        System.out.println("Кiлькiсть елементiв в LinkedHashSet: " + valueSet.size());
        System.out.println("Повторних входжень, вiдкинутих LinkedHashSet: " + (sourceValueCount - valueSet.size()));
    }
}
