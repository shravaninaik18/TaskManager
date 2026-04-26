import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    public void selectedOption(int choice){
        switch(choice){
            case 1: addTask();
            break;
            case 2: viewTask();
            break;
            case 3: markTaskCompleted();
            break;
            case 4: deleteTask();
            break;
            case 5: exit();
            break;
            default:
                System.out.println("Incorrect option selected");
        }

    }
    Scanner sc = new Scanner(System.in);
    ArrayList<Task> tasks = new ArrayList<>();
    public void addTask(){
        System.out.println("Enter your task details");
        String taskName = sc.nextLine();
        Task newtask = new Task(0, taskName, false);
        


        
    }
    public void viewTask(){
        System.out.println("view task called");

    }
    public void markTaskCompleted(){
        System.out.println("mark task called");
    }
    public void deleteTask(){
        System.out.println("delete task called");
    }
    public void exit(){
        System.out.println("exit called");
    }
}
