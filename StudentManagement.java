public class StudentManagement
{
	public static void main(String[] args)
	{
		Student s1= new Student(1,"Alice","CSE",9.2);
		Student s2= new Student(2, "Bob", "AIML",9.0);
		Student s3= new Student(3, "Charlie","IT",8.9);

		s1.displayDetails();
		s2.displayDetails();
		s3.displayDetails();	

		Student s4= new Student();
		s4.displayDetails();		
	}
}
