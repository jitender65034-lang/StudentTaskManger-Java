import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title) {
        tasks.add(new Task(title));
    }

    public void showTasks() {

        if(tasks.size()==0){
            System.out.println("No tasks available.");
            return;
        }

        for(int i=0;i<tasks.size();i++){
            System.out.println((i+1)+". "+tasks.get(i));
        }
    }

    public void completeTask(int index){

        if(index>=0 && index<tasks.size()){
            tasks.get(index).markCompleted();
        }
    }

    public void deleteTask(int index){

        if(index>=0 && index<tasks.size()){
            tasks.remove(index);
        }
    }
}