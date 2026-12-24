public class Student
{
	int roll;
	String name;
	String branch;
	double cg;
	
	public Student(int roll, String name, String branch, double cg)
	{
		this.roll= roll;
		this.name= name;
		this.branch= branch;
		this.cg= cg;
	}
	
	public Student()
	{
		this(0,"Unknown", "Undeclared", 0.0);
	}

	void displayDetails()
	{
		System.out.println("Roll No. "+ roll);
		System.out.println("Name "+name);
		System.out.println("Branch "+branch);
		System.out.println("CGPA "+cg);
	}

	void updateCGPA(double newCG)
	{
		cg=newCG;
	}

	boolean checkDistinction()
	{
		return cg >=8.5;
	}
}
