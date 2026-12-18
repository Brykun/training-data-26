import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/**
 * Клас BasicDataOperationsUsingMap реалізує операції з колекціями типу Map для зберігання пар ключ-значення.
 *
 * <p>Ключ - record {@link Rose} з характеристиками троянди, значення - Ім’я садівника троянди.</p>
 *
 * <p>Операції, які виконуються для кожного типу Map:</p>
 * <ul>
 *   <li>пошук за ключем;</li>
 *   <li>пошук за значенням (сортування списку пар + binarySearch);</li>
 *   <li>виведення пар ключ-значення на консоль до і після сортування;</li>
 *   <li>сортування за ключами;</li>
 *   <li>визначення найменшого й найбільшого ключа;</li>
 *   <li>додавання пари ключ-значення;</li>
 *   <li>видалення за ключем;</li>
 *   <li>видалення за значенням.</li>
 * </ul>
 */
public class BasicDataOperationsUsingMap {
    private static final Rose KEY_TO_SEARCH_AND_DELETE =
    new Rose("Аваланш", "білий");

private static final Rose KEY_TO_ADD =
    new Rose("Новаліс", "бузковий");

private static final String VALUE_TO_SEARCH_AND_DELETE = "Андрій";
private static final String VALUE_TO_ADD = "Тетяна";

    /**
     * Компаратор для сортування Map.Entry за значеннями String (іменем садівника).
     * Використовує природний порядок рядків - String.compareTo().
     */
    private static final Comparator<Map.Entry<Rose, String>> GARDENER_COMPARATOR = Map.Entry.comparingByValue();

    private HashMap<Rose, String> hashMap;
    private TreeMap<Rose, String> treeMap;

    /**
     * Record Rose зберігає характеристики троянди: сорт (variety) і колір (color).
     *
     * <p>Record автоматично генерує:</p>
     * <ul>
     *   <li>приватні final поля variety і color та канонічний конструктор;</li>
     *   <li>методи доступу variety() і color();</li>
     *   <li>equals() і hashCode(), які враховують усі компоненти record (variety і color).</li>
     * </ul>
     *
     * <p>Вручну реалізовано:</p>
     * <ul>
     *   <li>compareTo() - природний порядок: сорт за зростанням, потім колір за зростанням;</li>
     *   <li>toString() - формат Rose{variety='...', color=...}, доповнений хеш-кодом.</li>
     * </ul>
     *
     * @param variety сорт троянди, наприклад "Глорія Деї"
     * @param color колір квітки
     */
    public record Rose(String variety, String color) implements Comparable<Rose> {

        /**
         * Компактний конструктор перевіряє, що характеристики задані.
         * Завдяки цьому в compareTo() не потрібно окремо обробляти значення null.
         */
        public Rose {
            Objects.requireNonNull(variety, "variety не може бути null");
            Objects.requireNonNull(color, "color не може бути null");
        }

        /**
         * Порівнює цю троянду з іншою для визначення природного порядку сортування.
         *
         * <p>Критерій порівняння: сорт (variety) за зростанням, а для однакових сортів - колір (color) за зростанням.</p>
         *
         * <p>Метод використовується:</p>
         * <ul>
         *   <li>TreeMap - для автоматичного впорядкування ключів;</li>
         *   <li>Collections.sort() - для сортування списку ключів.</li>
         * </ul>
         *
         * <p>Метод узгоджений з equals(): compareTo() повертає 0 тоді й лише тоді,
         * коли variety і color однакові, тобто коли equals() повертає true.</p>
         *
         * @param other троянда для порівняння
         * @return від'ємне число, якщо ця троянда іде раніше за other; 0, якщо вони рівні;
         *         додатне число, якщо ця троянда іде пізніше за other
         */
        @Override
        public int compareTo(Rose other) {
            // Спочатку порівнюємо за сортом (за зростанням)
            int varietyComparison = this.variety.compareTo(other.variety);
            if (varietyComparison != 0) {
                return varietyComparison;
            }
            // Якщо сорти однакові, порівнюємо за кольором (за зростанням)
            return this.color.compareTo(other.color);
        }

        /**
         * Повертає рядкове представлення троянди.
         * Хеш-код додано, щоб у логах було видно, від чого залежить порядок елементів у HashMap.
         *
         * @return рядок у форматі Rose{variety='...', color=..., hashCode=...}
         */
        @Override
        public String toString() {
            return "Rose{variety='" + variety + "', color='" + color + "', hashCode=" + hashCode() + "}";
         }
    }
    /**
     * Конструктор, який ініціалізує об'єкт готовими даними.
     *
     * @param hashMap HashMap з початковими даними (ключ: Rose, значення: Ім’я садівника)
     * @param treeMap TreeMap з початковими даними (ключ: Rose, значення: Ім’я садівника)
     */
    BasicDataOperationsUsingMap(HashMap<Rose, String> hashMap, TreeMap<Rose, String> treeMap) {
        this.hashMap = hashMap;
        this.treeMap = treeMap;
    }

    /**
     * Виконує комплекс операцій з HashMap і TreeMap: пошук, виведення, сортування, додавання, видалення.
     */
    public void executeDataOperations() {
        // Спочатку працюємо з HashMap
        System.out.println("========= Операції з HashMap =========");
        System.out.println("Початковий розмір HashMap: " + hashMap.size());

        // Пошук до сортування
        findByKeyInHashMap();
        findByValueInHashMap();
        findMinMaxKeyInHashMap();

        printHashMap();
        sortHashMap();
        printHashMap();

        // Пошук після сортування
        findByKeyInHashMap();
        findByValueInHashMap();
        findMinMaxKeyInHashMap();

        addEntryToHashMap();

        removeByKeyFromHashMap();
        removeByValueFromHashMap();

        System.out.println("Кінцевий розмір HashMap: " + hashMap.size());

        // Потім обробляємо TreeMap
        System.out.println("\n\n========= Операції з TreeMap =========");
        System.out.println("Початковий розмір TreeMap: " + treeMap.size());

        findByKeyInTreeMap();
        findByValueInTreeMap();
        findMinMaxKeyInTreeMap();

        printTreeMap();

        addEntryToTreeMap();

        removeByKeyFromTreeMap();
        removeByValueFromTreeMap();

        System.out.println("Кінцевий розмір TreeMap: " + treeMap.size());
    }

    // ===== Методи для HashMap =====

    /**
     * Виводить вміст HashMap.
     * HashMap не гарантує жодного порядку елементів: він залежить від hashCode() ключів.
     */
    private void printHashMap() {
        System.out.println("\n=== Пари ключ-значення в HashMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Rose, String> entry : hashMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в HashMap");
    }

    /**
     * Сортує HashMap за ключами.
     * Використовує Collections.sort() з природним порядком Rose (Rose.compareTo())
     * і перезаписує hashMap новою HashMap, заповненою у відсортованому порядку.
     *
     * <p>Увага: HashMap не зберігає порядок додавання, тому після сортування порядок
     * виведення не зміниться. Зберегти відсортований порядок може LinkedHashMap.</p>
     */
    private void sortHashMap() {
        long timeStart = System.nanoTime();

        // Створюємо список ключів і сортуємо за природним порядком Rose
        List<Rose> sortedKeys = new ArrayList<>(hashMap.keySet());
        Collections.sort(sortedKeys);

        // Створюємо нову HashMap і додаємо пари у порядку відсортованих ключів
        HashMap<Rose, String> sortedHashMap = new HashMap<>();
        for (Rose key : sortedKeys) {
            sortedHashMap.put(key, hashMap.get(key));
        }

        // Перезаписуємо оригінальну hashMap
        hashMap = sortedHashMap;

        PerformanceTracker.displayOperationTime(timeStart, "сортування HashMap за ключами");
    }

    /**
     * Здійснює пошук елемента за ключем в HashMap.
     * Використовує Rose.hashCode() для вибору кошика та Rose.equals() для порівняння ключів.
     */
    void findByKeyInHashMap() {
        long timeStart = System.nanoTime();

        boolean found = hashMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в HashMap");

        if (found) {
            String value = hashMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Ім’я садівника: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в HashMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в HashMap.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInHashMap() {
        long timeStart = System.nanoTime();

        // Створюємо список пар та сортуємо його за значеннями
        List<Map.Entry<Rose, String>> entries = new ArrayList<>(hashMap.entrySet());
        Collections.sort(entries, GARDENER_COMPARATOR);

        // Тимчасова пара для пошуку: ключ не потрібен, порівнюється лише значення
        Map.Entry<Rose, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, GARDENER_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в HashMap");

        if (position >= 0) {
            Map.Entry<Rose, String> foundEntry = entries.get(position);
            System.out.println("Ім’я садівника '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Троянда: " + foundEntry.getKey());
        } else {
            System.out.println("Ім’я садівника '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в HashMap.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в HashMap.
     * HashMap не зберігає порядок ключів, тому потрібен перебір усіх ключів - O(n),
     * і сортування HashMap цього не змінює.
     */
    void findMinMaxKeyInHashMap() {
        if (hashMap.isEmpty()) {
            System.out.println("HashMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Rose minKey = Collections.min(hashMap.keySet());
        Rose maxKey = Collections.max(hashMap.keySet());

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в HashMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до HashMap.
     */
    void addEntryToHashMap() {
        long timeStart = System.nanoTime();

        hashMap.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до HashMap");

        System.out.println("Додано новий запис: троянда='" + KEY_TO_ADD + "', Ім’я садівника='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з HashMap за ключем.
     */
    void removeByKeyFromHashMap() {
        long timeStart = System.nanoTime();

        String removedValue = hashMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з HashMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Ім’я садівника було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з HashMap за значенням.
     */
    void removeByValueFromHashMap() {
        long timeStart = System.nanoTime();

        List<Rose> keysToRemove = new ArrayList<>();
        for (Map.Entry<Rose, String> entry : hashMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Rose key : keysToRemove) {
            hashMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з HashMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з іменем садівника '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    // ===== Методи для TreeMap =====

    /**
     * Виводить вміст TreeMap.
     * TreeMap завжди впорядкована за ключами (сорт за зростанням, колір за зростанням).
     */
    private void printTreeMap() {
        System.out.println("\n=== Пари ключ-значення в TreeMap ===");
        long timeStart = System.nanoTime();

        for (Map.Entry<Rose, String> entry : treeMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        PerformanceTracker.displayOperationTime(timeStart, "виведення пар ключ-значення в TreeMap");
    }

    /**
     * Здійснює пошук елемента за ключем в TreeMap.
     * Використовує Rose.compareTo() для навігації по червоно-чорному дереву.
     */
    void findByKeyInTreeMap() {
        long timeStart = System.nanoTime();

        boolean found = treeMap.containsKey(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "пошук за ключем в TreeMap");

        if (found) {
            String value = treeMap.get(KEY_TO_SEARCH_AND_DELETE);
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' знайдено. Ім’я садівника: " + value);
        } else {
            System.out.println("Елемент з ключем '" + KEY_TO_SEARCH_AND_DELETE + "' відсутній в TreeMap.");
        }
    }

    /**
     * Здійснює пошук елемента за значенням в TreeMap.
     * Сортує список Map.Entry за значеннями та використовує бінарний пошук.
     */
    void findByValueInTreeMap() {
        long timeStart = System.nanoTime();

        List<Map.Entry<Rose, String>> entries = new ArrayList<>(treeMap.entrySet());
        Collections.sort(entries, GARDENER_COMPARATOR);

        Map.Entry<Rose, String> searchEntry = new AbstractMap.SimpleEntry<>(null, VALUE_TO_SEARCH_AND_DELETE);

        int position = Collections.binarySearch(entries, searchEntry, GARDENER_COMPARATOR);

        PerformanceTracker.displayOperationTime(timeStart, "бінарний пошук за значенням в TreeMap");

        if (position >= 0) {
            Map.Entry<Rose, String> foundEntry = entries.get(position);
            System.out.println("Ім’я садівника '" + VALUE_TO_SEARCH_AND_DELETE + "' знайдено. Троянда: " + foundEntry.getKey());
        } else {
            System.out.println("Ім’я садівника '" + VALUE_TO_SEARCH_AND_DELETE + "' відсутнє в TreeMap.");
        }
    }

    /**
     * Визначає найменший і найбільший ключі в TreeMap.
     * TreeMap реалізує SequencedMap (Java 21) і впорядкована за Rose.compareTo(),
     * тому перший і останній записи - це найменший і найбільший ключі; перебір не потрібен.
     */
    void findMinMaxKeyInTreeMap() {
        if (treeMap.isEmpty()) {
            System.out.println("TreeMap порожня: найменшого й найбільшого ключа немає.");
            return;
        }

        long timeStart = System.nanoTime();

        Rose minKey = treeMap.firstEntry().getKey();
        Rose maxKey = treeMap.lastEntry().getKey();

        PerformanceTracker.displayOperationTime(timeStart, "визначення найменшого й найбільшого ключа в TreeMap");

        System.out.println("Найменший ключ: " + minKey + ", найбільший ключ: " + maxKey);
    }

    /**
     * Додає новий запис до TreeMap.
     */
    void addEntryToTreeMap() {
        long timeStart = System.nanoTime();

        treeMap.put(KEY_TO_ADD, VALUE_TO_ADD);

        PerformanceTracker.displayOperationTime(timeStart, "додавання запису до TreeMap");

        System.out.println("Додано новий запис: троянда='" + KEY_TO_ADD + "', Ім’я садівника='" + VALUE_TO_ADD + "'");
    }

    /**
     * Видаляє запис з TreeMap за ключем.
     */
    void removeByKeyFromTreeMap() {
        long timeStart = System.nanoTime();

        String removedValue = treeMap.remove(KEY_TO_SEARCH_AND_DELETE);

        PerformanceTracker.displayOperationTime(timeStart, "видалення за ключем з TreeMap");

        if (removedValue != null) {
            System.out.println("Видалено запис з ключем '" + KEY_TO_SEARCH_AND_DELETE + "'. Ім’я садівника було: " + removedValue);
        } else {
            System.out.println("Ключ '" + KEY_TO_SEARCH_AND_DELETE + "' не знайдено для видалення.");
        }
    }

    /**
     * Видаляє записи з TreeMap за значенням.
     */
    void removeByValueFromTreeMap() {
        long timeStart = System.nanoTime();

        List<Rose> keysToRemove = new ArrayList<>();
        for (Map.Entry<Rose, String> entry : treeMap.entrySet()) {
            if (VALUE_TO_SEARCH_AND_DELETE.equals(entry.getValue())) {
                keysToRemove.add(entry.getKey());
            }
        }

        for (Rose key : keysToRemove) {
            treeMap.remove(key);
        }

        PerformanceTracker.displayOperationTime(timeStart, "видалення за значенням з TreeMap");

        System.out.println("Видалено " + keysToRemove.size() + " записів з іменем садівника '" + VALUE_TO_SEARCH_AND_DELETE + "'");
    }

    /**
     * Головний метод для запуску програми.
     */
    public static void main(String[] args) {
        // Початкові дані (ключ: Rose, значення: Ім’я садівника).
        // Map.of() створює незмінну Map, тому з неї створюються копії, які можна змінювати.
        Map<Rose, String> roses = Map.of(
    new Rose("Глорія Деї", "жовтий"), "Софія",
    new Rose("Ред Наомі", "червоний"), "Андрій",
    new Rose("Аваланш", "білий"), "Катерина",
    new Rose("Глорія Деї", "кремовий"), "Максим",
    new Rose("Блек Баккара", "бордовий"), "Олена",
    new Rose("Мона Ліза", "рожевий"), "Андрій",
    new Rose("Аваланш", "кремовий"), "Юлія",
    new Rose("Ред Наомі", "малиновий"), "Богдан",
    new Rose("Фламентанц", "червоний"), "Дарина",
    new Rose("Аспірин", "білий"), "Ігор"
);

        HashMap<Rose, String> hashMap = new HashMap<>(roses);
        TreeMap<Rose, String> treeMap = new TreeMap<>(roses);

        // Створюємо об'єкт і виконуємо операції
        BasicDataOperationsUsingMap operations = new BasicDataOperationsUsingMap(hashMap, treeMap);
        operations.executeDataOperations();
    }
}
