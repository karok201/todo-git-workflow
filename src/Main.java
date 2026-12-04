import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    private static final TaskList tasks = new TaskList();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = in.nextLine().trim();
            switch (choice) {
                case "1" -> addTask(in);
                case "0" -> {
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
}
