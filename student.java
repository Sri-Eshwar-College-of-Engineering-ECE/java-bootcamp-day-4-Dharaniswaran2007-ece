import java.util.Scanner;
public class student {
	int rollno;
	String name;
	
	void display() {
		System.out.println("Roll No:"+rollno);
		System.out.println("Name:"+name);
	}


public static void main(String [] args) {
	Scanner scanner=new Scanner(System.in);
	student student1=new student();
	student student2=new student();
	System.out.println("enter the details of student1:");
	System.out.println("enter roll no:");
	student1.rollno=scanner.nextInt();
	System.out.println("Enter Name:");
	student1.name=scanner.next();
	
	System.out.println("enter the deatils of student2:");
	System.out.println("enter rollno:");
	student2.rollno=scanner.nextInt();
	System.out.println("enter name:");
	student2.name=scanner.next();
	
	System.out.println("\n student 1 deatils:");
	student1.display();
	System.out.println("\n student 2 deatils:");
	student2.display();
	
	scanner.close();
}
	
	
}
