import java.util.Scanner;


public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String list = "-----TASK MANAGER-----\n 1. Add Task\n 2. View Task\n 3. Mark Task Complete\n 4. Delete Task\n 5. Exit";
        System.out.println(list);
        System.out.println("Enter number to proceed");
        int choice = scanner.nextInt();
        TaskManager taskSwitch = new TaskManager();
        taskSwitch.selectedOption(choice);
        scanner.close();

    }
}