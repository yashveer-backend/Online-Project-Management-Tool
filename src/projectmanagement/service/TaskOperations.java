package projectmanagement.service;

public interface TaskOperations {

    boolean updateTaskStatus(int taskId, String newStatus);
}