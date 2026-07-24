package com.umang.taskflow;

import com.umang.taskflow.pattern.strategy.SortContext;
import com.umang.taskflow.pattern.strategy.PrioritySortStrategy;
import com.umang.taskflow.pattern.strategy.DueDateSortStrategy;
import com.umang.taskflow.pattern.strategy.EstimatedTimeSortStrategy;

import java.util.List;

import com.umang.taskflow.pattern.command.CommandInvoker;
import com.umang.taskflow.pattern.command.CreateTaskCommand;
import com.umang.taskflow.pattern.command.UpdateTaskCommand;
import com.umang.taskflow.pattern.command.DeleteTaskCommand;

import com.umang.taskflow.pattern.observer.NotificationObserver;
import com.umang.taskflow.pattern.observer.TaskManager;

import com.umang.taskflow.pattern.factory.TaskFactory;

import com.umang.taskflow.controller.CategoryController;

import com.umang.taskflow.model.Category;

import com.umang.taskflow.config.DatabaseManager;

import com.umang.taskflow.controller.AuthController;
import com.umang.taskflow.controller.TaskController;

import com.umang.taskflow.enums.Priority;

import com.umang.taskflow.model.Task;
import com.umang.taskflow.model.User;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        DatabaseManager.getInstance();

        Scanner sc = new Scanner(System.in);

        AuthController authController = new AuthController();
        TaskController taskController = new TaskController();
        CategoryController categoryController = new CategoryController();

        TaskManager manager = new TaskManager();
        manager.addObserver(new NotificationObserver());

        CommandInvoker invoker = new CommandInvoker();

        while (true) {

            System.out.println("\n========== TASKFLOW ==========");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Create Task");
            System.out.println("4. View Tasks");
            System.out.println("5. Update Task Status");
            System.out.println("6. Delete Task");
            System.out.println("7. Dashboard");
            System.out.println("8. Create Category");
            System.out.println("9. View Categories");
            System.out.println("10. Search Tasks");
            System.out.println("11. Sort Tasks");
            System.out.println("12. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1: {

                    System.out.print("Username: ");
                    String username = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Password: ");
                    String password = sc.nextLine();

                    User user = new User(
                            0,
                            username,
                            email,
                            password,
                            LocalDateTime.now()
                    );

                    if (authController.register(user)) {
                        System.out.println("\n Registration Successful");
                    } else {
                        System.out.println("\n Registration Failed");
                    }

                    break;

                }

                case 2: {

                    System.out.print("Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Password: ");
                    String loginPassword = sc.nextLine();

                    User loggedUser = authController.login(loginEmail, loginPassword);

                    if (loggedUser != null) {
                        System.out.println("\n Welcome " + loggedUser.getUsername());
                    } else {
                        System.out.println("\n Invalid Credentials");
                    }

                    break;
                }

                case 3: {

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Description: ");
                    String description = sc.nextLine();

                    System.out.print("Priority (LOW, MEDIUM, HIGH): ");
                    Priority priority = Priority.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Due in how many days: ");
                    int days = Integer.parseInt(sc.nextLine());

                    System.out.print("Estimated Minutes: ");
                    int estimatedMinutes = Integer.parseInt(sc.nextLine());

                    System.out.print("Category ID: ");
                    int categoryId = Integer.parseInt(sc.nextLine());

                    System.out.print("User ID: ");
                    int userId = Integer.parseInt(sc.nextLine());

                    Task task = TaskFactory.createTask(
                            title,
                            description,
                            priority,
                            estimatedMinutes,
                            categoryId,
                            userId
                    );

                    task.setDueDate(LocalDateTime.now().plusDays(days));

                    CreateTaskCommand command = new CreateTaskCommand(taskController, task);
                    invoker.execute(command);

                    manager.notifyObservers("Task Created", task);

                    break;
                }

                case 4: {

                    System.out.println("\n========== TASKS ==========");

                    for (Task t : taskController.getAllTasks()) {

                        System.out.println("--------------------------------");
                        System.out.println("ID : " + t.getId());
                        System.out.println("Title : " + t.getTitle());
                        System.out.println("Description : " + t.getDescription());
                        System.out.println("Priority : " + t.getPriority());
                        System.out.println("Status : " + t.getStatus());
                        System.out.println("Due : " + t.getDueDate());
                        System.out.println("Estimated : " + t.getEstimatedMinutes() + " mins");
                        System.out.println("Category ID : " + t.getCategoryId());
                        System.out.println("User ID : " + t.getUserId());
                    }

                    break;
                }

                case 5: {

                    System.out.print("Task ID: ");
                    int taskId = Integer.parseInt(sc.nextLine());

                    System.out.println("1. PENDING");
                    System.out.println("2. IN_PROGRESS");
                    System.out.println("3. COMPLETED");

                    System.out.print("Choose Status: ");

                    int option = Integer.parseInt(sc.nextLine());

                    String status = switch (option) {
                        case 1 -> "PENDING";
                        case 2 -> "IN_PROGRESS";
                        case 3 -> "COMPLETED";
                        default -> "PENDING";
                    };

                    UpdateTaskCommand command =
                            new UpdateTaskCommand(taskController, taskId, status);

                    invoker.execute(command);

                    Task temp = new Task();
                    temp.setTitle("Task ID : " + taskId);

                    manager.notifyObservers("Task Updated", temp);

                    break;
                }

                case 6: {

                    System.out.print("Enter Task ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    DeleteTaskCommand command =
                            new DeleteTaskCommand(taskController, deleteId);

                    invoker.execute(command);

                    Task temp = new Task();
                    temp.setTitle("Task ID : " + deleteId);

                    manager.notifyObservers("Task Deleted", temp);

                    break;
                }

                case 7: {

                    System.out.println("\n========== DASHBOARD ==========");

                    System.out.println("Total Tasks      : " + taskController.getTotalTasks());
                    System.out.println("Completed Tasks  : " + taskController.getCompletedTasks());
                    System.out.println("Pending Tasks    : " + taskController.getPendingTasks());
                    System.out.println("High Priority    : " + taskController.getHighPriorityTasks());

                    break;
                }

                case 8: {

                    Category category = new Category();

                    System.out.print("Category Name: ");
                    category.setName(sc.nextLine());

                    if (categoryController.createCategory(category)) {
                        System.out.println(" Category Created");
                    } else {
                        System.out.println(" Failed");
                    }

                    break;
                }

                case 9: {

                    System.out.println("\n========== CATEGORIES ==========");

                    for (Category c : categoryController.getAllCategories()) {

                        System.out.println(
                                c.getId() + " -> " + c.getName()
                        );

                    }

                    break;
                }

                case 10: {

                    System.out.println("1. PENDING");
                    System.out.println("2. IN_PROGRESS");
                    System.out.println("3. COMPLETED");

                    System.out.print("Choose: ");

                    int search = Integer.parseInt(sc.nextLine());

                    String searchStatus = switch (search) {

                        case 1 -> "PENDING";
                        case 2 -> "IN_PROGRESS";
                        case 3 -> "COMPLETED";
                        default -> "PENDING";

                    };

                    for (Task t : taskController.searchByStatus(searchStatus)) {

                        System.out.println("--------------------------------");
                        System.out.println("ID : " + t.getId());
                        System.out.println("Title : " + t.getTitle());
                        System.out.println("Priority : " + t.getPriority());
                        System.out.println("Status : " + t.getStatus());
                        System.out.println("Due : " + t.getDueDate());

                    }

                    break;
                }

                case 11: {

                    System.out.println("\n===== SORT TASKS =====");
                    System.out.println("1. Priority");
                    System.out.println("2. Due Date");
                    System.out.println("3. Estimated Time");

                    System.out.print("Choose: ");
                    int sortChoice = Integer.parseInt(sc.nextLine());

                    List<Task> tasks = taskController.getAllTasks();

                    SortContext context = null;

                    switch (sortChoice) {

                        case 1:
                            context = new SortContext(new PrioritySortStrategy());
                            break;

                        case 2:
                            context = new SortContext(new DueDateSortStrategy());
                            break;

                        case 3:
                            context = new SortContext(new EstimatedTimeSortStrategy());
                            break;

                        default:
                            System.out.println("Invalid Choice");
                            break;
                    }

                    if (context != null) {

                        tasks = context.execute(tasks);

                        System.out.println("\n========== SORTED TASKS ==========");

                        for (Task t : tasks) {

                            System.out.println("--------------------------------");
                            System.out.println("ID : " + t.getId());
                            System.out.println("Title : " + t.getTitle());
                            System.out.println("Priority : " + t.getPriority());
                            System.out.println("Status : " + t.getStatus());
                            System.out.println("Due : " + t.getDueDate());
                            System.out.println("Estimated : " + t.getEstimatedMinutes() + " mins");
                        }

                    }

                    break;
                }

                case 12: {

                    System.out.println("Thank you for using TaskFlow!");
                    sc.close();
                    System.exit(0);

                    break;
                    }

                default: {
                    System.out.println(" Invalid Choice");
                    break;
                }

            }
        }
    }
}