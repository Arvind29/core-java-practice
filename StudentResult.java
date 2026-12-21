public class StudentResult
{
	public static void main(String[] args)
	{
		String stud_name="Alice";
		int Roll_no= 1;

		int phy=80;
		int chem=85;
		int math=80;

		int total=phy+chem+math;
		double avg= total/3;
		double percentage= (total/300)*100;

		System.out.println("Student Result: ");
		if (math>=40 && phy >=40 && chem >=40)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}		
	}
}
