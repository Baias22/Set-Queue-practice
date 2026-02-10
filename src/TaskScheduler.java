import java.util.ArrayDeque;
public class TaskScheduler {
    private ArrayDeque<String> tasks = new ArrayDeque<>();
    public void addTask(String task, boolean highPriority) {
        if (highPriority) {
            tasks.offerFirst(task);
        } else {
            tasks.offerLast(task);
        }
    }
    public String processTask() {
        if (tasks.isEmpty()) {
            return "No tasks";
        }
        return tasks.pollFirst();
    }

    public void showTasks() {
        System.out.println(tasks);
    }
    public static void main(String[] args) {
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask("submit homework (discret mathematics)", false);
        scheduler.addTask("Call to mom", true);
        scheduler.addTask("practice korean ", false);
        scheduler.addTask("submit homework(java)", true);

        scheduler.showTasks();
        System.out.println( scheduler.processTask());
        System.out.println(scheduler.processTask());
        scheduler.showTasks();
    }
}
