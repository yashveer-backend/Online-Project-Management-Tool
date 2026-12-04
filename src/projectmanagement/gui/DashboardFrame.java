
package projectmanagement.gui;

import projectmanagement.model.Project;
import projectmanagement.model.Task;
import projectmanagement.model.User;
import projectmanagement.service.ProjectDBService;

import projectmanagement.service.TaskDBService;

import projectmanagement.service.TaskUpdateThread;
import projectmanagement.service.UserDBService;

import projectmanagement.util.Role;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardFrame extends JFrame {




    private final UserDBService userDBService = new UserDBService();
    private final ProjectDBService projectDBService = new ProjectDBService();
    private final TaskDBService taskDBService = new TaskDBService();

    public DashboardFrame(User user) {



        setTitle("Dashboard -   loadDatabaseData(); Online Project Management Tool");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel welcomeLabel = new JLabel(
                "Welcome, " + user.getName()
                        + " | Role: " + user.getRole(),
                SwingConstants.CENTER
        );

        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(welcomeLabel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 15, 15));

        if (user.getRole() == Role.ADMIN) {
            createAdminDashboard(user, menuPanel);

        } else if (user.getRole() == Role.PROJECT_MANAGER) {
            createManagerDashboard(user, menuPanel);

        } else if (user.getRole() == Role.TEAM_MEMBER) {
            createTeamMemberDashboard(user, menuPanel);
        }

        panel.add(menuPanel, BorderLayout.CENTER);
        add(panel);
    }



    private int getNextUserId() {

        int maxId = 0;

        for (User user : userDBService.getAllUsers()) {
            maxId = Math.max(maxId, user.getUserId());
        }

        return maxId + 1;
    }

    private int getNextProjectId() {

        int maxId = 100;

        for (Project project : projectDBService.getAllProjects()) {
            maxId = Math.max(maxId, project.getProjectId());
        }

        return maxId + 1;
    }

    private int getNextTaskId() {

        int maxId = 1000;

        for (Task task : taskDBService.getAllTasks()) {
            maxId = Math.max(maxId, task.getTaskId());
        }

        return maxId + 1;
    }

    private void createAdminDashboard(User user, JPanel menuPanel) {

        JButton usersButton = new JButton("User Management");
        JButton projectButton = new JButton("Project Management");
        JButton performanceButton = new JButton("Performance");
        JButton logoutButton = new JButton("Logout");

        usersButton.addActionListener(e -> manageUsers());

        projectButton.addActionListener(e -> manageProjects(user));

        performanceButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    "===== PERFORMANCE =====\n\n"
                            + "Total Users: " + userDBService.getAllUsers().size()
                            + "\nTotal Projects: " + projectDBService.getAllProjects().size()
                            + "\nTotal Tasks: " + taskDBService.getAllTasks().size(),
                    "Performance",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        logoutButton.addActionListener(e -> logout());

        menuPanel.add(usersButton);
        menuPanel.add(projectButton);
        menuPanel.add(performanceButton);
        menuPanel.add(logoutButton);
    }

    private void manageUsers() {

        String[] options = {
                "View Users",
                "Add User",
                "Delete User",
                "Cancel"
        };

        String choice = (String) JOptionPane.showInputDialog(
                this,
                "Select an option:",
                "User Management",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == null || choice.equals("Cancel")) {
            return;
        }

        if (choice.equals("View Users")) {

            List<User> users = userDBService.getAllUsers();

            if (users.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No users found.");
                return;
            }

            StringBuilder details = new StringBuilder();

            for (User u : users) {
                details.append(u).append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    details.toString(),
                    "All Users",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else if (choice.equals("Add User")) {

            String name = JOptionPane.showInputDialog(this, "Enter User Name:");

            if (name == null || name.trim().isEmpty()) {
                return;
            }

            String email = JOptionPane.showInputDialog(this, "Enter Email:");

            if (email == null || email.trim().isEmpty()) {
                return;
            }

            String password = JOptionPane.showInputDialog(this, "Enter Password:");

            if (password == null || password.trim().isEmpty()) {
                return;
            }

            String[] roles = {
                    "ADMIN",
                    "PROJECT_MANAGER",
                    "TEAM_MEMBER"
            };

            String selectedRole = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Role:",
                    "User Role",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    roles,
                    roles[2]
            );

            if (selectedRole == null) {
                return;
            }

            for (User existingUser : userDBService.getAllUsers()) {
                if (existingUser.getEmail().equalsIgnoreCase(email.trim())) {
                    JOptionPane.showMessageDialog(this, "Email already exists.");
                    return;
                }
            }

            User newUser = new User(
                    getNextUserId(),
                    name.trim(),
                    email.trim(),
                    password,
                    Role.valueOf(selectedRole)
            );

            boolean success = userDBService.addUser(newUser);

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "User created successfully!\n\n" +
                                "User ID: " + newUser.getUserId() +
                                "\nName: " + newUser.getName() +
                                "\nEmail: " + newUser.getEmail() +
                                "\nRole: " + newUser.getRole()
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to create user. Please check the database."
                );
            }

        } else if (choice.equals("Delete User")) {

            String idInput = JOptionPane.showInputDialog(
                    this,
                    "Enter User ID to delete:"
            );

            if (idInput == null) {
                return;
            }

            try {
                int userId = Integer.parseInt(idInput.trim());

                User userToDelete = null;

                for (User u : userDBService.getAllUsers()) {
                    if (u.getUserId() == userId) {
                        userToDelete = u;
                        break;
                    }
                }

                if (userToDelete == null) {
                    JOptionPane.showMessageDialog(this, "User not found.");
                    return;
                }

                if (userToDelete.getRole() == Role.ADMIN) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Admin user cannot be deleted."
                    );
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete User ID: " + userId + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm == JOptionPane.YES_OPTION) {

                    boolean deleted = userDBService.deleteUser(userId);

                    if (deleted) {
                        JOptionPane.showMessageDialog(this, "User deleted successfully.");
                    } else {
                        JOptionPane.showMessageDialog(
                                this,
                                "Failed to delete user. Please check the database."
                        );
                    }
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid User ID."
                );
            }
        }
    }

    private void manageProjects(User user) {

        String[] options = {
                "View Projects",
                "Add Project",
                "Cancel"
        };

        String choice = (String) JOptionPane.showInputDialog(
                this,
                "Select an option:",
                "Project Management",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == null || choice.equals("Cancel")) {
            return;
        }

        if (choice.equals("View Projects")) {

            List<Project> projects = projectDBService.getAllProjects();

            if (projects.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No projects found.");
                return;
            }

            StringBuilder details = new StringBuilder();

            for (Project project : projects) {
                details.append(project).append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    details.toString(),
                    "All Projects",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else if (choice.equals("Add Project")) {

            String name = JOptionPane.showInputDialog(
                    this,
                    "Enter Project Name:"
            );

            if (name == null || name.trim().isEmpty()) {
                return;
            }

            String description = JOptionPane.showInputDialog(
                    this,
                    "Enter Project Description:"
            );

            if (description == null || description.trim().isEmpty()) {
                return;
            }

            String[] statuses = {
                    "ACTIVE",
                    "PENDING",
                    "COMPLETED"
            };

            String status = (String) JOptionPane.showInputDialog(
                    this,
                    "Select Project Status:",
                    "Project Status",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    statuses,
                    statuses[0]
            );

            if (status == null) {
                return;
            }

            Project project = new Project(
                    getNextProjectId(),
                    name.trim(),
                    description.trim(),
                    status,
                    user.getUserId()
            );
            boolean success = projectDBService.addProject(project);

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Project created successfully!\n\n" +
                                "Project ID: " + project.getProjectId() +
                                "\nProject Name: " + project.getProjectName() +
                                "\nDescription: " + project.getDescription() +
                                "\nStatus: " + project.getStatus()
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to create project. Please check the database."
                );
            }


        }
    }

    private void createManagerDashboard(User user, JPanel menuPanel) {

        JButton manageProjectsButton = new JButton("Manage Projects");
        JButton taskButton = new JButton("Assign Tasks");
        JButton teamButton = new JButton("Team Members");
        JButton logoutButton = new JButton("Logout");

        manageProjectsButton.addActionListener(e -> manageProjects(user));

        taskButton.addActionListener(e -> assignTask());

        teamButton.addActionListener(e -> {

            StringBuilder members = new StringBuilder();
            boolean found = false;

            for (User u : userDBService.getAllUsers()) {

                if (u.getRole() == Role.TEAM_MEMBER) {

                    members.append(
                            "User ID: " + u.getUserId()
                                    + "\nName: " + u.getName()
                                    + "\nEmail: " + u.getEmail()
                                    + "\nRole: " + u.getRole()
                                    + "\n\n"
                    );

                    found = true;
                }
            }

            if (found) {
                JOptionPane.showMessageDialog(
                        this,
                        members.toString(),
                        "Team Members",
                        JOptionPane.INFORMATION_MESSAGE
                );
            } else {
                JOptionPane.showMessageDialog(this, "No team members found.");
            }
        });

        logoutButton.addActionListener(e -> logout());

        menuPanel.add(manageProjectsButton);
        menuPanel.add(taskButton);
        menuPanel.add(teamButton);
        menuPanel.add(logoutButton);
    }

    private void assignTask() {

        String taskName = JOptionPane.showInputDialog(
                this,
                "Enter Task Name:"
        );

        if (taskName == null || taskName.trim().isEmpty()) {
            return;
        }

        String description = JOptionPane.showInputDialog(
                this,
                "Enter Task Description:"
        );

        if (description == null || description.trim().isEmpty()) {
            return;
        }

        try {
            int projectId = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Enter Project ID:").trim()
            );

            int assignedTo = Integer.parseInt(
                    JOptionPane.showInputDialog(this, "Enter Team Member User ID:").trim()
            );

            boolean projectExists = false;

            for (Project project : projectDBService.getAllProjects()) {
                if (project.getProjectId() == projectId) {
                    projectExists = true;
                    break;
                }
            }

            if (!projectExists) {
                JOptionPane.showMessageDialog(this, "Project ID not found.");
                return;
            }

            User assignedUser = null;

            for (User u : userDBService.getAllUsers()) {
                if (u.getUserId() == assignedTo) {
                    assignedUser = u;
                    break;
                }
            }

            if (assignedUser == null || assignedUser.getRole() != Role.TEAM_MEMBER) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid Team Member User ID."
                );
                return;
            }

            Task task = new Task(
                    getNextTaskId(),
                    taskName.trim(),
                    description.trim(),
                    "PENDING",
                    projectId,
                    assignedTo
            );

            boolean success = taskDBService.addTask(task);

            if (success) {
                JOptionPane.showMessageDialog(
                        this,
                        "Task assigned successfully!\n\n"
                                + "Task ID: " + task.getTaskId()
                                + "\nTask Name: " + task.getTaskName()
                                + "\nProject ID: " + task.getProjectId()
                                + "\nAssigned To User ID: " + task.getAssignedTo()
                                + "\nStatus: " + task.getStatus()
                );
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Failed to assign task. Please check the database."
                );
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric IDs."
            );
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Required input was cancelled."
            );
        }
    }

    private void createTeamMemberDashboard(User user, JPanel menuPanel) {

        JButton myTasksButton = new JButton("My Tasks");
        JButton projectDetailsButton = new JButton("Project Details");
        JButton updateTaskButton = new JButton("Update Task");
        JButton logoutButton = new JButton("Logout");

        myTasksButton.addActionListener(e -> {

            List<Task> tasks = taskDBService.getTasksForUser(user.getUserId());

            if (tasks.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No tasks assigned to you.");
                return;
            }

            StringBuilder details = new StringBuilder();

            for (Task task : tasks) {
                details.append(task).append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    details.toString(),
                    "My Tasks",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        projectDetailsButton.addActionListener(e -> {

            List<Project> projects = projectDBService.getAllProjects();

            if (projects.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No projects found.");
                return;
            }

            StringBuilder details = new StringBuilder();

            for (Project project : projects) {
                details.append(project).append("\n\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    details.toString(),
                    "Project Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        updateTaskButton.addActionListener(e -> {

            String taskIdInput = JOptionPane.showInputDialog(
                    this,
                    "Enter Task ID:"
            );

            if (taskIdInput == null) {
                return;
            }

            try {
                int taskId = Integer.parseInt(taskIdInput.trim());

                boolean taskBelongsToUser = false;

                for (Task task : taskDBService.getTasksForUser(user.getUserId())) {
                    if (task.getTaskId() == taskId) {
                        taskBelongsToUser = true;
                        break;
                    }
                }

                if (!taskBelongsToUser) {
                    JOptionPane.showMessageDialog(
                            this,
                            "This task is not assigned to your account."
                    );
                    return;
                }

                String[] statuses = {
                        "PENDING",
                        "IN_PROGRESS",
                        "COMPLETED"
                };

                String newStatus = (String) JOptionPane.showInputDialog(
                        this,
                        "Select New Status:",
                        "Update Task",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        statuses,
                        statuses[0]
                );

                if (newStatus == null) {
                    return;
                }

                TaskUpdateThread updateThread =
                        new TaskUpdateThread(taskId, newStatus);

                updateThread.start();

                JOptionPane.showMessageDialog(
                        this,
                        "Task status update request submitted.\n"
                                + "Check My Tasks again after the update completes."
                );

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid Task ID."
                );
            }
        });

        logoutButton.addActionListener(e -> logout());

        menuPanel.add(myTasksButton);
        menuPanel.add(projectDetailsButton);
        menuPanel.add(updateTaskButton);
        menuPanel.add(logoutButton);
    }

    private void logout() {

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();

            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        }
    }
}
