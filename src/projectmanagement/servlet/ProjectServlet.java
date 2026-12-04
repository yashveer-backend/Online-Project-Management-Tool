
package projectmanagement.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import projectmanagement.model.Project;
import projectmanagement.service.ProjectDBService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/projects")
public class ProjectServlet extends HttpServlet {

    private final ProjectDBService projectDBService =
            new ProjectDBService();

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

        List<Project> projects = projectDBService.getAllProjects();

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try (PrintWriter out = response.getWriter()) {

            out.print("{\"projects\":[");

            for (int i = 0; i < projects.size(); i++) {

                Project project = projects.get(i);

                if (i > 0) {
                    out.print(",");
                }

                out.print("{");
                out.print("\"projectId\":" + project.getProjectId() + ",");
                out.print("\"projectName\":\"" +
                        escape(project.getProjectName()) + "\",");
                out.print("\"description\":\"" +
                        escape(project.getDescription()) + "\",");
                out.print("\"status\":\"" +
                        escape(project.getStatus()) + "\",");
                out.print("\"managerId\":" + project.getManagerId());
                out.print("}");
            }

            out.print("]}");
        }
    }

    private String escape(String value) {

        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}
