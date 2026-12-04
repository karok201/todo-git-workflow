import java.time.LocalDate;

/** Одна задача списка: текст и срок выполнения (срок может отсутствовать). */
public final class Task {
    private static final String SEPARATOR = "|";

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

    /** Строка задачи в файле: поля через «|», срок в формате ISO. */
    public String toLine() {
        String date = deadline == null ? "" : deadline.toString();
        return text + " " + SEPARATOR + " " + date;
    }

    /** Разбирает строку файла на поля. */
    public static Task fromLine(String line) {
        String[] parts = line.split("\\s*\\|\\s*", 2);
        LocalDate deadline = parts.length > 1 && !parts[1].isEmpty()
                ? LocalDate.parse(parts[1]) : null;
        return new Task(parts[0], deadline);
    }

    @Override
    public String toString() {
        return deadline == null ? text : text + " (до " + deadline + ")";
    }
}
