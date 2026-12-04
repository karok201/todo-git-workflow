import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Чтение и запись списка задач в текстовый файл. */
public final class TaskStorage {
    private final Path file;

    public TaskStorage(Path file) {
        this.file = file;
    }

    /** Загружает задачи из файла; если файла нет — список остаётся пустым. */
    public void load(TaskList tasks) throws IOException {
        if (!Files.exists(file)) {
            return;
        }
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            if (!line.isBlank()) {
                tasks.add(Task.fromLine(line));
            }
        }
    }

    /** Записывает все задачи в файл, по одной строке на задачу. */
    public void save(TaskList tasks) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (Task task : tasks.all()) {
            sb.append(task.toLine()).append(System.lineSeparator());
        }
        Files.writeString(file, sb.toString(), StandardCharsets.UTF_8);
    }
}
