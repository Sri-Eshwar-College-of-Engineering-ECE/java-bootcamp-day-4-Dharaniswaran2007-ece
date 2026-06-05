import java.util.Scanner;
public class employee {
	String employeename;
	static int count;

	public static void main (String [] args) {
		Scanner scanner=new Scanner(System.in);
		employee emp1=new employee();
		count++;
		employee emp2=new employee();
		count++;
		employee emp3=new employee();
		count++;
		System.out.println("enter the name of employee1:");
		emp1.employeename = scanner.next();
		System.out.println("enter the name of employee2:");
		emp2.employeename = scanner.next();
		System.out.println("enter the name of employee3:");
		emp3.employeename = scanner.next();
		System.out.println("total no. of employees :"+count);
		scanner.close();
	}
}

