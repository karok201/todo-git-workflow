import java.time.LocalDate;

/** Одна задача списка: текст и срок выполнения (срок может отсутствовать). */
public final class Task {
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

    /** Строка для хранения в файле. */
    public String toLine() {
        return text;
    }

    /** Восстанавливает задачу из строки файла. */
    public static Task fromLine(String line) {
        return new Task(line, null);
    }

    @Override
    public String toString() {
        return deadline == null ? text : text + " (до " + deadline + ")";
    }
}
