# Personal Task Tracker

A Java console program for adding, listing and completing tasks. Tasks are kept in memory, so they are lost when the program closes.

## Requirements

JDK 16 or newer. Check your version with `java -version`.

## Compile and run

From this folder, in a terminal:

```
javac -d out src/Main.java src/Task.java src/TaskList.java
java -cp out Main
```

Or in IntelliJ IDEA, open `src/Main.java` and click the green arrow next to `public class Main`.

## Menu

1. Add task (title, priority and an optional due date in `YYYY-MM-DD` format)
2. List tasks (unfinished first, completed ones marked `[DONE]`)
3. Complete task (by its id)
4. Exit
5. List tasks due today or overdue
