// The LocalDate library is imported for the due date feature.
import java.time.LocalDate;

//The is the class which handles every task on the to-do list
public class Task
{
    //This section defines all the possible attributes every task on the to-do list can have
    private final int id;
    private final String title;
    private final String priority;
    private final LocalDate dueDate;
    private boolean completed;

    //CONSTRUCTOR:It initializes the attributes of each created task
    public Task(int id, String title, String priority, LocalDate dueDate)
    {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.dueDate = dueDate;
        this.completed = false;
    }

    // GETTERS: let other classes read the id,itle,and Completed without being able to change it.
    public int getId() {
       return id;
    }
    public String getTitle() {
       return title;
    }
    // GETTER: tells other classes whether the task is finished.
    public boolean isCompleted() {
       return completed;
    }

  //OTHER METHODS:
    //Marks the task as Completed
    public void markCompleted() {
               completed = true;
    }

    // Returns true if the task is unfinished and due today or earlier.
    public boolean isDueTodayOrOverdue()
    {
      if (completed || dueDate == null) {
             return false;
        }
        return !dueDate.isAfter(LocalDate.now());
    }

    // @Override says we are replacing the default toString() all objects have.
     @Override
    public String toString() {
        String status = completed ? "[DONE]" : "[    ]";
        String due = dueDate == null ? "none" : dueDate.toString();
        return status + " #" + id + " " + title + " | Priority: " + priority + " | Due: " + due;
    }
}
