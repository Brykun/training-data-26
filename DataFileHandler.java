import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.YearMonth;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Клас DataFileHandler управляє роботою з файлами даних YearMonth.
 */
public class DataFileHandler {
    /**
     * Завантажує масив об'єктів YearMonth з файлу.
     * 
     * @param filePath Шлях до файлу з даними.
     * @return Масив об'єктів YearMonth.
     */
   public static YearMonth[] loadArrayFromFile(String filePath) {
    try (BufferedReader fileReader = new BufferedReader(new FileReader(filePath))) {
        return fileReader.lines()
                .map(currentLine -> currentLine.trim().replaceAll("^\\uFEFF", ""))
                .filter(currentLine -> !currentLine.isEmpty())
                .map(YearMonth::parse)
                .toArray(YearMonth[]::new);
    } catch (IOException ioException) {
        throw new java.io.UncheckedIOException("Не вдалося прочитати " + filePath, ioException);
    }
}
    /**
     * Зберігає масив об'єктів YearMonth у файл.
     * 
     * @param valueArray Масив об'єктів YearMonth.
     * @param filePath Шлях до файлу для збереження.
     */
    public static void writeArrayToFile(YearMonth[] valueArray, String filePath) {
    try (BufferedWriter fileWriter = new BufferedWriter(new FileWriter(filePath))) {
        String content = Arrays.stream(valueArray)
                .map(YearMonth::toString)
                .collect(Collectors.joining(System.lineSeparator()));

        fileWriter.write(content);
        if (valueArray.length > 0) {
            fileWriter.newLine();
        }
    } catch (IOException ioException) {
        throw new java.io.UncheckedIOException("Не вдалося записати " + filePath, ioException);
    }
}
}
