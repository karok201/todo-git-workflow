import java.util.ArrayList;
import java.util.List;

/** Список задач в памяти. */
public final class TaskList {
    private final List<Task> tasks = new ArrayList<>();

    public void add(Task task) {
        tasks.add(task);
    }

    public Task get(int index) {
        return tasks.get(index);
    }

    public List<Task> all() {
        return List.copyOf(tasks);
    }

    public int size() {
        return tasks.size();
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    /** Удаляет задачу по номеру (с нуля) и возвращает её. */
    public Task remove(int index) {
        return tasks.remove(index);
    }

    /** Строки для печати списка: «1. текст (до даты)» или «— список пуст —». */
    public List<String> numbered() {
        List<String> lines = new ArrayList<>();
        if (tasks.isEmpty()) {
            lines.add("— список пуст —");
            return lines;
        }
        for (int i = 0; i < tasks.size(); i++) {
            lines.add((i + 1) + ". " + tasks.get(i));
        }
        return lines;
    }
}
