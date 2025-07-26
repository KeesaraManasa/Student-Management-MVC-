

import Controller.StudentController;
import Model.Student;
import View.StudentView;
public class Main {
	public static void main(String args[]) {
		Student Model=new Student(77,"Yoshi","GNT");
		StudentView View=new StudentView();
		StudentController Controller=new StudentController(Model,View);
		Controller.displayStudent();
	}

}
