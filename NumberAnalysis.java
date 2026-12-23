import java.util.Scanner;
 
public class NumberAnalysis
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int choice;
		
		do
		{
			System.out.println("1. Even or Odd");
			System.out.println("2. Prime Number");
			System.out.println("3. Multiplication Table");
			System.out.println("4. Sum of Digits");
			System.out.println("5. Exit");

			System.out.println("Enter Your Choice: ");
			choice=sc.nextInt();

			switch (choice)
				{
					case 1:
						{
							System.out.println("Enter a Number: ");
							int num= sc.nextInt();
							if (num%2==0)
							{
								System.out.println("Even");
							}
							else
							{
								System.out.println("Odd");
							}
							break;
						}
					case 2:
						{
							System.out.println("Enter a Number: ");
							int num= sc.nextInt();
							boolean isPrime= true;
							if (num <=1)
							{
								isPrime= false;
							}
							else
							{
								for(int i=2;i*i<=num;i++)
								{
									if(num % i==0)
									{
										isPrime=false;
										break;
									}
								}
							}
							if (isPrime)
							{
								System.out.println(num+ "is a Prime Number");
							}
							else
							{
								System.out.println(num+ "is not a Prime Number");
							}
							break;
						}

					case 3:
						{
							System.out.println("Enter a NUmber: ");
							int num= sc.nextInt();

							for(int i=1; i<=10;i++)
								{
									System.out.println(num+"X"+i+"="+(num*i));
								}
								break;
						}
	
					case 4:
						{
							System.out.println("Enter a number: ");
							int num= sc.nextInt();
							num= Math.abs(num);
							int sum=0;

							while(num>0)
							{
								int digit = num%10;
								sum=sum+digit;
								num=num/10;
							}
							System.out.println("Sum of digits is "+sum);
							break;
						}
			
					case 5:
						{
							System.out.println("Exiting...");
							break;
						}
					default:
						System.out.println("Invalid Choice! ");
						break;
				}
			}
		while(choice !=5);
	}
}
