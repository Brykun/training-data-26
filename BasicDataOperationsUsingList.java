import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Collectors;

/**
 * Клас BasicDataOperationsUsingList реалізує операції з колекціями типу ArrayList для даних YearMonth.
 *
 * <p>Методи класу:</p>
 * <ul>
 *   <li>{@link #executeDataOperations()} - Виконує комплекс операцій з даними.</li>
 *   <li>{@link #performArraySorting()} - Упорядковує масив елементів YearMonth.</li>
 *   <li>{@link #findInArray()} - Здійснює пошук елемента в масиві YearMonth.</li>
 *   <li>{@link #locateMinMaxInArray()} - Визначає найменше і найбільше значення в масиві.</li>
 *   <li>{@link #sortList()} - Сортує колекцію List з YearMonth.</li>
 *   <li>{@link #findInList()} - Пошук конкретного значення в списку.</li>
 *   <li>{@link #locateMinMaxInList()} - Пошук мінімального і максимального значення в списку.</li>
 * </ul>
 */
public class BasicDataOperationsUsingList {
    private boolean listSorted = false;
    private boolean arraySorted = false;
    private YearMonth valueToSearch;
    private YearMonth[] valueArray;
    private List<YearMonth> valueList;

    /**
     * Конструктор, який iнiцiалiзує об'єкт з готовими даними.
     *
     * @param valueToSearch Значення для пошуку
     * @param valueArray Масив YearMonth
     */
    BasicDataOperationsUsingList(YearMonth valueToSearch, YearMonth[] valueArray) {
        this.valueToSearch = valueToSearch;
        this.valueArray = valueArray.clone();
        this.valueList = new ArrayList<>(Arrays.asList(valueArray));
    }

    /**
     * Виконує комплексні операції з структурами даних.
     *
     * Метод завантажує масив і список об'єктів YearMonth,
     * здійснює сортування та пошукові операції.
     */
    public void executeDataOperations(int year) {
        // спочатку працюємо з колекцією List
        System.out.println("List: до сортування");
        analyzeCondition(valueList, listSorted, year);
        findInList();
        locateMinMaxInList();

        sortList();
        System.out.println("List: після сортування");
        analyzeCondition(valueList, listSorted, year);

        findInList();
        locateMinMaxInList();

        // потім обробляємо масив дати та часу
        System.out.println("Масив: до сортування");
        analyzeCondition(valueArray, arraySorted, year);
        findInArray();
        locateMinMaxInArray();

        performArraySorting();
        System.out.println("Масив: після сортування");
        analyzeCondition(valueArray, arraySorted, year);

        findInArray();
        locateMinMaxInArray();

        // зберігаємо до окремого файлу відсортований вміст ArrayList
        DataFileHandler.writeArrayToFile(valueList.toArray(new YearMonth[0]), BasicDataOperations.SORTED_FILE_PREFIX + ".list.data");
    }

    /**
     * Упорядковує масив об'єктів YearMonth за зростанням.
     * Фіксує та виводить тривалість операції сортування в наносекундах.
     */
    void performArraySorting() {
        long timeStart = System.nanoTime();

        valueArray = Arrays.stream(valueArray)
        .sorted()
        .toArray(YearMonth[]::new);
        arraySorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування масиву YearMonth[]");
    }

    /**
     * Здійснює пошук конкретного значення в масиві дати та часу.
     */
    void findInArray() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в масивi YearMonth[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (arraySorted) {
            position = Arrays.binarySearch(valueArray, valueToSearch);
      } else {
    position = IntStream.range(0, valueArray.length)
            .filter(i -> valueArray[i].compareTo(valueToSearch) == 0)
            .findFirst()
            .orElse(-1);
}

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в масивi за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в масиві.");
        }
    }

    /**
     * Визначає найменше та найбільше значення в масиві дати та часу.
     */
    void locateMinMaxInArray() {
        if (valueArray == null || valueArray.length == 0) {
            System.out.println("Масив є пустим або не ініціалізованим.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної дати в масивi YearMonth[], " + (arraySorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        YearMonth minValue = valueArray[0];
        YearMonth maxValue = valueArray[0];

        if (arraySorted) {
            // у відсортованому масиві граничні значення лежать на його кінцях
            maxValue = valueArray[valueArray.length - 1];
       } else {
    minValue = Arrays.stream(valueArray)
            .min(YearMonth::compareTo)
            .orElseThrow();

    maxValue = Arrays.stream(valueArray)
            .max(YearMonth::compareTo)
            .orElseThrow();
}

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в масивi: " + minValue);
        System.out.println("Найбільше значення в масивi: " + maxValue);
    }

    /**
     * Шукає конкретне значення дати та часу в колекції ArrayList.
     */
    void findInList() {
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "пошук елемента '" + valueToSearch + "' в ArrayList<YearMonth>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        int position = -1;
        if (listSorted) {
            position = Collections.binarySearch(valueList, valueToSearch);
       } else {
    long elementsBeforeMatch = valueList.stream()
            .takeWhile(value -> value.compareTo(valueToSearch) != 0)
            .count();

    position = elementsBeforeMatch < valueList.size()
            ? (int) elementsBeforeMatch : -1;
}


        PerformanceTracker.displayOperationTime(timeStart, operationName);

        if (position >= 0) {
            System.out.println("Елемент '" + valueToSearch + "' знайдено в ArrayList за позицією: " + position);
        } else {
            System.out.println("Елемент '" + valueToSearch + "' відсутній в ArrayList.");
        }
    }

    /**
     * Визначає найменше і найбільше значення в колекції ArrayList з датами.
     */
    void locateMinMaxInList() {
        if (valueList == null || valueList.isEmpty()) {
            System.out.println("Колекція ArrayList є пустою або не ініціалізованою.");
            return;
        }

        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "визначення мiнiмальної i максимальної дати в ArrayList<YearMonth>, " + (listSorted ? "після сортування" : "до сортування");
        long timeStart = System.nanoTime();

        YearMonth minValue;
        YearMonth maxValue;

        if (listSorted) {
            // у відсортованому списку граничні значення лежать на його кінцях
            minValue = valueList.get(0);
            maxValue = valueList.get(valueList.size() - 1);
        } else {
           minValue = valueList.stream()
        .min(YearMonth::compareTo)
        .orElseThrow();

maxValue = valueList.stream()
        .max(YearMonth::compareTo)
        .orElseThrow();
        }

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        System.out.println("Найменше значення в List: " + minValue);
        System.out.println("Найбільше значення в List: " + maxValue);
    }

    /**
     * Упорядковує колекцію List з об'єктами YearMonth за зростанням.
     * Відстежує та виводить час виконання операції сортування.
     */
    void sortList() {
        long timeStart = System.nanoTime();

        valueList = valueList.stream()
        .sorted()
        .collect(Collectors.toCollection(ArrayList::new));
        listSorted = true;

        PerformanceTracker.displayOperationTime(timeStart, "сортування ArrayList<YearMonth>");
    }

    // BEGIN CONDITION
    /** вибірка даних; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(YearMonth[] values, boolean sorted, int year) {
        YearMonth.of(year, 1);
        String conditionDescription = "значення за " + year + " рік";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("Масив: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: масив YearMonth[], " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
              YearMonth[] matches = sorted
                ? Arrays.stream(values)
                        .dropWhile(value -> value.getYear() < year)
                        .takeWhile(value -> value.getYear() == year)
                        .toArray(YearMonth[]::new)
                : Arrays.stream(values)
                        .filter(value -> value.getYear() == year)
                        .toArray(YearMonth[]::new);

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        Arrays.stream(matches).forEach(System.out::println);
        System.out.println("У масиві знайдено " + matches.length + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return matches.length;
    }

    /** вибірка даних; sorted=true лише для даних, упорядкованих за зростанням. */
    public int analyzeCondition(List<YearMonth> values, boolean sorted, int year) {
        YearMonth.of(year, 1);
        String conditionDescription = "значення за " + year + " рік";
        String phase = sorted ? "після сортування" : "до сортування";
        System.out.println("List: вибірка даних " + phase + ". Умова: " + conditionDescription);
        // назву операції будуємо до заміру, щоб склеювання рядка не потрапило у вимір
        String operationName = "вибірка даних: ArrayList<YearMonth>, " + phase + ", умова: " + conditionDescription;
        long timeStart = System.nanoTime();
                List<YearMonth> matches = sorted
                ? values.stream()
                        .dropWhile(value -> value.getYear() < year)
                        .takeWhile(value -> value.getYear() == year)
                        .toList()
                : values.stream()
                        .filter(value -> value.getYear() == year)
                        .toList();

        PerformanceTracker.displayOperationTime(timeStart, operationName);

        matches.forEach(System.out::println);
        System.out.println("У List знайдено " + matches.size() + " входжень (повтори враховано). Умова: " + conditionDescription + ".");
        return matches.size();
    }
    // END CONDITION
}
