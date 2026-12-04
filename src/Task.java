import java.time.LocalDate;

/** Одна задача списка: текст и срок выполнения (срок может отсутствовать). */
public final class Task {
    private static final String SEPARATOR = ";";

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

    /** Строка для хранения в файле: текст и срок через разделитель. */
    public String toLine() {
        return text + SEPARATOR + (deadline == null ? "" : deadline);
    }

    /** Восстанавливает задачу из строки файла. */
    public static Task fromLine(String line) {
        String[] parts = line.split(SEPARATOR, 2);
        String text = parts[0].trim();
        LocalDate deadline = null;
        if (parts.length > 1 && !parts[1].isBlank()) {
            deadline = LocalDate.parse(parts[1].trim());
        }
        return new Task(text, deadline);
    }

    @Override
    public String toString() {
        return deadline == null ? text : text + " (до " + deadline + ")";
    }
}
