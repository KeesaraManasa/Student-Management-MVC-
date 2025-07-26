package Controller;
import Model.Student;
import View.StudentView;

public class StudentController {
	private Student Model;
	private StudentView View;
	public StudentController(Student Model,StudentView View)
	{
		this.Model=Model;
		this.View=View;
	}
	public void displayStudent() {
		View.print(Model.getId(),Model.getName(),Model.getAddress());
	}
}


