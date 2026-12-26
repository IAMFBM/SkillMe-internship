// Import LocalDate to work with due dates.
import java.time.LocalDate;
// Import the error Java throws when text is not a valid date.
import java.time.format.DateTimeParseException;
// Import Scanner, which reads what the user types.
import java.util.Scanner;

// Main shows the menu and connects each option to the right TaskList method.
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskList taskList = new TaskList();

    public static void main(String[] args) {

        boolean running = true;

        // Repeat the menu until the user chooses Exit.
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                // Option 1: ask for the details and add a task.
                case "1" -> addTask();
                // Option 2: show all tasks.
                case "2" -> taskList.listTasks();
                // Option 3: ask for an id and complete that task.
                case "3" -> completeTask();
                // Option 4: set running to false, which ends the loop.
                case "4" -> running = false;
                // Option 5: show only tasks due today or overdue.
                case "5" -> taskList.listDueTasks();
                // Anything else is not a valid option.
                default -> System.out.println("Invalid option. Please enter a number from 1 to 5.");
            }
        }

        System.out.println("DONE!");
    }

    // Prints the menu options.
    private static void printMenu()
    {
        System.out.println();
        System.out.println("=== Task Tracker ===");
        System.out.println("1) Add task");
        System.out.println("2) List tasks");
        System.out.println("3) Complete task");
        System.out.println("4) Exit");
        System.out.println("5) List tasks due today or overdue");
        System.out.print("Choose an option: ");
    }

       private static void addTask() {
        // Ask for the title.
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        // A task without a title makes no sense, so check for that.
        if (title.isEmpty()) {
            System.out.println("Error: the title cannot be empty.");
            return;
        }
        // Get a valid priority from the user.
        String priority = readPriority();
        // Get a valid due date from the user (null if they skip it).
        LocalDate dueDate = readDueDate();
        // Add the task and keep the returned object for the message below.
        Task task = taskList.addTask(title, priority, dueDate);
        // Confirm that the task was added and show its id.
        System.out.println("Added task #" + task.getId() + ": " + task.getTitle());
    }

    // Keeps asking until the user enters LOW, MEDIUM or HIGH.
    private static String readPriority() {
        while (true) {
            System.out.print("Priority (LOW, MEDIUM, HIGH): ");
            String priority = scanner.nextLine().trim().toUpperCase();
            if (priority.equals("LOW") || priority.equals("MEDIUM") || priority.equals("HIGH")) {
                return priority;
            }
            System.out.println("Error: please enter LOW, MEDIUM or HIGH.");
        }
    }

    // Keeps asking until the user enters a valid date or leaves it blank.
    private static LocalDate readDueDate() {
        while (true) {
            // Ask for the date and show the expected format.
            System.out.print("Due date (YYYY-MM-DD, or press Enter for none): ");
            String input = scanner.nextLine().trim();
            // Blank means the task has no due date.
            if (input.isEmpty()) {
                return null;
            }
            // "try" runs code that might fail.
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Error: that is not a valid date. Example: 2026-01-31");
            }
        }
    }

    // Asks for a task id and completes that task.
    private static void completeTask() {
        System.out.print("Id of the task to complete: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            taskList.completeTask(id);
        } catch (NumberFormatException e) {
            System.out.println("Error: the id must be a whole number.");
        }
    }
}
