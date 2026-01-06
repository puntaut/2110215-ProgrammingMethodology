package student;

public class CPStudent extends Student{
	private String advisor;
	
	public String getAdvisor() {
		return this.advisor;
	}
	
	public void setAdvisor(String advisor) {
		this.advisor = advisor;
	}
	
	// Child could have method that overwrite mother method!
	@Override
	public void printName() {
		System.out.println("I'm CP, my advisor is " + this.advisor);
	}

	
}
