package logic.task;


import java.util.ArrayList;

import interfaces.Duplicatable;

public class TaskManager {
	public static ArrayList<Task> getTaskByType(ArrayList<Class> types) {
    	// TODO implement this method
		ArrayList<Task> tasks = TaskList.getTasks();
		ArrayList<Task> returnTasks = new ArrayList<Task>();
		for (Task task: tasks) {
			for (Class c: types) {
				if (TaskManager.instanceOf(task.getClass(), c)) {
					returnTasks.add(task);
					break;
				}
			}
		}
        
        return returnTasks;
    }
	
    public static void deleteDuplicateTasks() {
    	// TODO implement this method
    	ArrayList<Task> toRemove = new ArrayList<>();
    	ArrayList<Task> tasks = TaskList.getTasks();
    	for (Task task: tasks) {
    		if (task instanceof Duplicatable && task.getName().contains("-")) {
    			toRemove.add(task);
    		}
    	}
    	tasks.removeAll(toRemove);
        
    }

    public static boolean instanceOf(Class checkClass, Class interfaceClass) {
        return interfaceClass.isAssignableFrom(checkClass);
    }
}
