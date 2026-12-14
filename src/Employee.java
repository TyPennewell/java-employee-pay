import java.util.Scanner;

public class Employee {

	
	public String Name;
	private double Hourly, Worked;
	private boolean Standing;
	
	public static String Job = "Walmart";
	public static int counter = 0;
	
	public Employee()
	{
		Name = "Blank";
		Hourly = 0;
		Worked = 0;
		Standing = false;
		counter++;
		
	}
	
	public Employee(String Na,double hr, double wrk, boolean stan )
	{
		Name = Na;
		Hourly = hr;
		Worked = wrk;
		Standing = stan;
		counter++;
	}
	public double CalculatePay()
	{
	
	double totalpay = 0;
	
	totalpay = Hourly * Worked;
		
	if(Standing)
	{
		totalpay = totalpay + 100; 
	
	}
	return totalpay; 
	
	}
	
	public String toString()
	{
		String output = "\nName: "+ Name;
		
		if(Standing)
		{
			output = output + "\nGood Standing: Yes (+100 bonus)";
		}
		else
		{
			output = output + "\nBad Standing: No (No Bonus)";
		}
		output = output + "\nTotal Pay: $" + CalculatePay();
		return output;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner kb = new Scanner(System.in);
		
		System.out.println("Welcome to Walmart's Employee Page: ");
		
		Employee employee1 = new Employee();
		
		employee1.Name = "Charles";
		employee1.Hourly = 25;
		employee1.Worked = 50;
		employee1.Standing = true;
		
		
		Employee employee2 = new Employee( "Nick", 40, 10, false);
		
		System.out.println("Employee #1: " + employee1.toString());
		employee1.CalculatePay();
		System.out.println("Employee #2: " + employee2.toString());
		employee2.CalculatePay();
		
		
		
	}

}
