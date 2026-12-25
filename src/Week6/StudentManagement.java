package Week6;
import java.util.ArrayList;

public class StudentManagement {
	static ArrayList<String> students = new ArrayList<>();
	public static void main(String[] args) {
		System.out.println("Welcome to Student Management System");
		System.out.println("-------------------------------------");
		
		System.out.println();
		
		addStudent("Riman");
		addStudent("Sony");
		addStudent("Amisha");
		addStudent("Janak");
		
		System.out.println();
		
		displayInfo();
	}
	
	public static void addStudent(String name) {
		students.add(name);
		System.out.println(name + " added successfully.");
	}
	
	public static void displayInfo() {
		for(String student:students) {
			System.out.println(student);
		}
	}
	
	public static void deleteStudent(String name) {
		if(students.remove(name)) {
			System.out.println(name+ " record deleted.");
		}
		else {
			System.out.println(name+ " record not found.");
		}
	}
}
