package logic.task;

import interfaces.Computable;
import interfaces.Duplicatable;
import interfaces.Parallelizable;
import logic.compute.ProcessUnit;

public class RenderTask extends Task implements Computable, Parallelizable, Duplicatable{
	public RenderTask(String name, double workload) {
		super(name, workload);
	}
	
	public double compute(ProcessUnit processUnit) {
		return processUnit.compute(this);
	}
	
	public double parallelCompute (ProcessUnit processUnit) {
		return processUnit.parallelCompute(this);
	}
	
	public void duplicateTask(int taskNumber) {
		for (int i = 1; i <= taskNumber; i++) {
			TaskList.addTasks(new RenderTask(this.getName() + "-" + i, this.getWorkload()));
		}
	}
	
	public String fullTaskName() {
		return "Rendering Task";
	}
	
}
