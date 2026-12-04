import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final TaskList tasks = new TaskList();
    private static final TaskStorage storage = new TaskStorage(Path.of("tasks.txt"));

    public static void main(String[] args) {
        loadTasks();
        Scanner in = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> addTask(in);
                case "2" -> showTasks();
                case "3" -> deleteTask(in);
                case "4" -> showHelp();
                case "0" -> {
                    saveTasks();
                    System.out.println("До свидания!");
                    return;
                }
                default -> System.out.println("Неизвестная команда");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Менеджер задач");
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать задачи");
        System.out.println("3. Удалить задачу");
        System.out.println("4. Справка");
        System.out.println("0. Выход");
        System.out.print("> ");
    }

    private static void addTask(Scanner in) {
        System.out.print("Текст задачи: ");
        String text = in.nextLine().trim();
        System.out.print("Срок (ГГГГ-ММ-ДД, Enter — без срока): ");
        String raw = in.nextLine().trim();
        LocalDate deadline = null;
        if (!raw.isEmpty()) {
            try {
                deadline = LocalDate.parse(raw);
            } catch (DateTimeParseException e) {
                System.out.println("Срок не распознан, задача добавлена без срока");
            }
        }
        try {
            Task task = new Task(text, deadline);
            tasks.add(task);
            System.out.println("Добавлено: " + task);
        } catch (IllegalArgumentException e) {
            System.out.println("Задача не добавлена: " + e.getMessage());
        }
    }

    private static void showTasks() {
        System.out.println("Задачи (" + tasks.size() + "):");
        for (String line : tasks.numbered()) {
            System.out.println("  " + line);
        }
    }

    private static void deleteTask(Scanner in) {
        if (tasks.isEmpty()) {
            System.out.println("Удалять нечего: список пуст");
            return;
        }
        showTasks();
        System.out.print("Номер задачи для удаления: ");
        String raw = in.nextLine().trim();
        int number;
        try {
            number = Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            System.out.println("Это не номер: " + raw);
            return;
        }
        if (number < 1 || number > tasks.size()) {
            System.out.println("Нет задачи с номером " + number
                    + ": в списке " + tasks.size() + " шт.");
            return;
        }
        Task removed = tasks.remove(number - 1);
        System.out.println("Удалено: " + removed);
    }

    private static void showHelp() {
        for (String line : Help.lines()) {
            System.out.println("  " + line);
        }
    }

    private static void loadTasks() {
        try {
            storage.load(tasks);
            System.out.println("Загружено задач: " + tasks.size());
        } catch (IOException | RuntimeException e) {
            System.out.println("Не удалось прочитать tasks.txt: " + e.getMessage());
        }
    }

    private static void saveTasks() {
        try {
            storage.save(tasks);
            System.out.println("Задач сохранено: " + tasks.size());
        } catch (IOException e) {
            System.out.println("Не удалось записать tasks.txt: " + e.getMessage());
        }
    }
}
