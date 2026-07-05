import java.util.Scanner;

public class TestDB {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskDAO dao = new TaskDAO();

        System.out.println("1. Add Task");
        System.out.println("2. Show Tasks");
        System.out.println("3. Delete Task");
        System.out.println("4. Update Task Status");

        int choice = sc.nextInt();

        if (choice == 1) {
            sc.nextLine();
            System.out.print("Enter task: ");
            String task = sc.nextLine();
            dao.insertTask(task);
        }

        if (choice == 2) {
            dao.showTasks();
        }

        if (choice == 3) {
            System.out.print("Enter task id to delete: ");
            int id = sc.nextInt();
            dao.deleteTask(id);
        }

        if (choice == 4) {
            System.out.print("Enter task id: ");
            int id = sc.nextInt();

            sc.nextLine();
            System.out.print("Enter status (Pending/Completed): ");
            String status = sc.nextLine();

            dao.updateTaskStatus(id, status);
        }
    }
}