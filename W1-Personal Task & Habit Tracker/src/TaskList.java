/* LocalDate, ArrayList,Comparator,and List are imported so: tasks
 can be given a due date, ArrayList can be used in the code, and
 sort items respectively
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// TaskList stores all the tasks and contains the actions we can do on them.
public class TaskList {

    // The collection holding every task
    private final List<Task> tasks = new ArrayList<>();
    // The id the next new task will receive. The first task gets 1.
    private int nextId = 1;

    // Creates a task, stores it in the list and returns it to the caller.
    public Task addTask(String title, String priority, LocalDate dueDate) {
        Task task = new Task(nextId, title, priority, dueDate);
        nextId++;
        tasks.add(task);
        return task;
    }

    // Tries to complete the task with the given id, and prints what happened.
    public void completeTask(int id) {
        Task task = findTask(id);
        if (task == null) {
            System.out.println("Error: no task found with id " + id + ".");
        } else if (task.isCompleted()) {
            System.out.println("Task #" + id + " is already completed.");
        } else {
            // Mark the task as finished.
            task.markCompleted();
            System.out.println("Completed task #" + id + ": " + task.getTitle());
        }
    }

    // Prints every task, with unfinished tasks first.
    public void listTasks() {
        // Check whether there is anything to show.
        if (tasks.isEmpty()) {
           System.out.println("No tasks yet.");
            return;
        }
        // stream() lets us process the tasks one step at a time.
        tasks.stream()
                /* Sort by completed status. false comes before true, so unfinished
                 tasks go first. Tasks with equal status keep their original order*/

                .sorted(Comparator.comparing(Task::isCompleted))
                .forEach(System.out::println);
    }

    // Prints only the unfinished tasks that are due today or overdue.
    public void listDueTasks() {

        List<Task> dueTasks = tasks.stream()
                .filter(Task::isDueTodayOrOverdue)
                .toList();
        if (dueTasks.isEmpty()) {
            System.out.println("No tasks are due today or overdue.");
            return;
        }
        for (Task task : dueTasks) {
            System.out.println(task);
        }
    }

    // Helper that searches for a task by id. It is private because only this class uses it.
    private Task findTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}
