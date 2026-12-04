
package projectmanagement.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import projectmanagement.model.Task;
import projectmanagement.service.TaskDBService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/tasks")
public class TaskServlet extends HttpServlet {

    private final TaskDBService taskDBService =
            new TaskDBService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<Task> tasks = taskDBService.getTasksForUser(userId);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.print("{\"tasks\":[");

            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);

                if (i > 0) out.print(",");

                out.print("{");
                out.print("\"taskId\":" + task.getTaskId() + ",");
                out.print("\"taskName\":\"" + escape(task.getTaskName()) + "\",");
                out.print("\"description\":\"" + escape(task.getDescription()) + "\",");
                out.print("\"status\":\"" + escape(task.getStatus()) + "\",");
                out.print("\"projectId\":" + task.getProjectId());
                out.print("}");
            }

            out.print("]}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String taskIdValue = request.getParameter("taskId");
        String newStatus = request.getParameter("status");

        if (taskIdValue == null || newStatus == null ||
                !taskIdValue.matches("\\d+") ||
                !newStatus.matches("PENDING|IN_PROGRESS|COMPLETED")) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        int taskId = Integer.parseInt(taskIdValue);

        int userId = (Integer) session.getAttribute("userId");

        boolean updated =
                taskDBService.updateTaskStatusForUser(
                        taskId, newStatus, userId
                );
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {
            if (updated) {
                out.print("{\"message\":\"Task status updated successfully\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                out.print("{\"message\":\"Task not found or update failed\"}");
            }
        }
    }

    private String escape(String value) {
        if (value == null) return "";

        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
