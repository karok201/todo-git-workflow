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
}
