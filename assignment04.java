import java.util.*;

class assignment04{
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);

		System.out.println("----------------------------------------------------------------------------------------------------");
		System.out.printf("|                               %30s                                     |\n","SALARY INFORMATION SYSTEM");
		System.out.println("----------------------------------------------------------------------------------------------------");
		System.out.println();
		System.out.println();
		System.out.println("        [1] Calculate Income Tax\n        [2] Calculate Annual Bounds\n        [3] Calculate Loan Amount");
		System.out.print("Enter an option to continue > ");
		String str=input.next(); 
		char optione=str.charAt(0); 
		double tax=0;
		double bonus=0;
		int n=0;
		double loanAmount=0;
		switch(optione){
			case '1':
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.printf("|                               %30s                                     |\n","SALARY INCOME TAX");
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employee Name : ");
			input.nextLine();
			String CtName=input.nextLine();
			System.out.print("Input Employee salary : ");
			double salary =input.nextDouble();
			if (salary<= 100000){
				tax = 0;
			}else if(salary<=141667){
				tax =(salary - 100000)*0.06;
			} else if(salary<= 183333){
				tax =(salary - 141667)*0.12 + 2500;
			} else if(salary<= 225000){
				tax =(salary - 183333)*0.18 + 7500;
			} else if(salary<=266667){
				tax =(salary - 225000)*0.24 + 15000;
			} else if(salary <= 308333){
				tax =(salary - 266667)*0.30 + 25000;
			}else{
				tax =(salary - 308333)*0.36 + 37500;
			}
			System.out.println();
			System.out.println();
			System.out.println("You have to pay Incom Tax per month : "+tax);
			
			
			
			
			break;
			
			case '2':
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.printf("|                               %30s                                     |\n","SALARY Annual Bonus");
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employee Name : ");
			input.nextLine();
			String name=input.nextLine();
			System.out.print("Input Employee salary : ");
			double salary2 =input.nextDouble();
			if (salary2 < 100000){
				bonus = 5000;
			} else if(salary2 <= 199999){
				bonus = salary2 * 0.10;
			} else if(salary2 <= 299999){
				bonus = salary2 * 0.15;
			} else if(salary2 <= 399999){
				bonus = salary2 * 0.20;
			}else{
				bonus = salary2 * 0.35;
			}
			System.out.println();
			System.out.println();
			System.out.printf("Annual bonus : %.1f\n ",+bonus);
			
			
			break;
			case '3':
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.printf("|                               %30s                                     |\n","SALARY Loan Amount");
			System.out.println("----------------------------------------------------------------------------------------------------");
			System.out.println();
			System.out.println();
			System.out.print("Input Employer Name : ");
			input.nextLine();
			String name3=input.nextLine();
			System.out.print("Input Employee salary : ");
			double salary3 =input.nextDouble();
			if (salary3<=50000){
				System.out.println("You can not get a loan because your salary lessthan Rs.50 000...");
			}else{
				System.out.print("Enter number of year : ");
				int year =input.nextInt();
					double monthlysalary = salary3 * 0.60;
					n = year * 12;
					double r = 0.15;
					loanAmount = monthlysalary * (1 - (1 / Math.pow(1 + (r / 12), n))) / (r / 12);
					int NetLoanAmount = (int) ((loanAmount + 500) / 1000) * 1000;
					System.out.println();
					System.out.println();
					System.out.println("You can get Loan Amount : " +NetLoanAmount);
				}
			break;
		}	
	}
}	
