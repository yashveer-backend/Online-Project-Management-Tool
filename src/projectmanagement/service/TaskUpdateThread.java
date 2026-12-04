package projectmanagement.service;

public class TaskUpdateThread extends Thread {

    private int taskId;
    private String newStatus;

    public TaskUpdateThread(int taskId, String newStatus) {
        this.taskId = taskId;
        this.newStatus = newStatus;
    }
    @Override
    public void run() {

        synchronized (TaskUpdateThread.class) {

            System.out.println(
                    "Thread " + Thread.currentThread().getName()
                            + " is updating task..."
            );

            TaskDBService taskDBService = new TaskDBService();

            boolean success = taskDBService.updateTaskStatus(
                    taskId,
                    newStatus
            );

            if (success) {
                System.out.println("Task update successful!");
            } else {
                System.out.println("Task update failed!");
            }
        }
    }

}