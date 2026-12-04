import java.time.LocalDate;

/** Одна задача списка: текст и срок выполнения (срок может отсутствовать). */
public final class Task {
    private static final char SEPARATOR = '|';

    private final String text;
    private final LocalDate deadline;

    public Task(String text, LocalDate deadline) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Текст задачи не может быть пустым");
        }
        this.text = text.trim();
        this.deadline = deadline;
    }

    public String text() {
        return text;
    }

    public LocalDate deadline() {
        return deadline;
    }

    /**
     * Строка задачи в файле: экранированный текст и срок через «|».
     * Разделитель выбран при слиянии веток: он не встречается в обычном тексте,
     * а если встретится, то экранируется обратной косой чертой.
     */
    public String toLine() {
        String date = deadline == null ? "" : deadline.toString();
        return escape(text) + SEPARATOR + date;
    }

    /** Восстанавливает задачу из строки файла. */
    public static Task fromLine(String line) {
        int index = separatorIndex(line);
        String text = index < 0 ? line : line.substring(0, index);
        String date = index < 0 ? "" : line.substring(index + 1).trim();
        LocalDate deadline = date.isEmpty() ? null : LocalDate.parse(date);
        return new Task(unescape(text), deadline);
    }

    /** Позиция первого неэкранированного разделителя или -1. */
    private static int separatorIndex(String line) {
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (current == '\\') {
                i++;
            } else if (current == SEPARATOR) {
                return i;
            }
        }
        return -1;
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace(String.valueOf(SEPARATOR), "\\" + SEPARATOR);
    }

    private static String unescape(String value) {
        return value.replace("\\" + SEPARATOR, String.valueOf(SEPARATOR)).replace("\\\\", "\\");
    }

    @Override
    public String toString() {
        return deadline == null ? text : text + " (до " + deadline + ")";
    }
}
