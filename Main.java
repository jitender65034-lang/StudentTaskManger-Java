import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        while(true){

            System.out.println("\n---- Task Manager ----");
            System.out.println("1 Add Task");
            System.out.println("2 View Tasks");
            System.out.println("3 Complete Task");
            System.out.println("4 Delete Task");
            System.out.println("5 Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.print("Enter task: ");
                    String title = sc.nextLine();
                    manager.addTask(title);
                    break;

                case 2:
                    manager.showTasks();
                    break;

                case 3:
                    System.out.print("Enter task number: ");
                    int c = sc.nextInt();
                    manager.completeTask(c-1);
                    break;

                case 4:
                    System.out.print("Enter task number: ");
                    int d = sc.nextInt();
                    manager.deleteTask(d-1);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}