import java.util.Scanner;
public class Car {
	String brand;
	int price;
	static String company="ABC Motors";
	void display() {
		System.out.println(company);
		System.out.println("the details of car:"+"brand:"+brand+"price:"+price);
	}
	public static void main(String [] args) {
		Scanner scanner=new Scanner(System.in);
		Car car1=new Car();
		Car car2=new Car();
		Car car3=new Car();
		System.out.println("enter the details of car1");
		System.out.println("enter the brand of car1:");
		car1.brand=scanner.next();
		System.out.println("enter the price of car1:");
		car1.price=scanner.nextInt();
		car1.display();
		
		System.out.println("enter the details of car2");
		System.out.println("enter the brand of car2:");
		car2.brand=scanner.next();
		System.out.println("enter the price of car2:");
		car2.price=scanner.nextInt();
		car2.display();
		
		System.out.println("enter the details of car3");
		System.out.println("enter the brand of car3:");
		car3.brand=scanner.next();
		System.out.println("enter the price of car3:");
		car3.price=scanner.nextInt();
		car3.display();
		
		scanner.close();

	}

}
