package package1;

public class student 
{
	int age;
	int rollNo;
	public void display1() 
	{
		System.out.println("this is method1");
	}
	public void display2() 
	{
		System.out.println("this is method2");
	}
	public static void main(String[] args) 
	{
		student Deepak = new student();
		Deepak.age=30;
		System.out.println(Deepak.age);
		Deepak.rollNo=1994;
		System.out.println(Deepak.rollNo);
		Deepak.display1();
		Deepak.display2();
		student Deep =new student();
		Deep.display1();
		Deep.display2();
		Deep.age=32;
		Deep.rollNo=1995;
		System.out.println(Deep.age);
		System.out.println(Deep.rollNo);
		
	}
}
