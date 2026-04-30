

//package bmicalculator;

import java.util.Scanner;
import java.util.Locale;

public class BmiCalculator{
	
	
	
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		scanner.useLocale(Locale.US);
	
		char repeat = 0;
	
		do{
			int unitChoice = getUnitChoice(scanner);
			double weight = (unitChoice ==1)? getvalidInput(scanner, "Enter your weight in kilogram :", 10,600)
					:getvalidInput(scanner, "Enter your weightin pounds", 22, 1300);
			double height = (unitChoice == 1)? getvalidInput(scanner, "Enter your height in meters :", 0.5,2.5)
					:getvalidInput(scanner, "Enter your height in inches",20,100);
					
			double bmi = calculateBMI(unitChoice,weight,height);
			
			System.out.println("Your BMI is " + bmi);
			
             if(bmi < 18.5){
			
			System.out.println("Underweight. See a doctor to rule out underlying issues!");
			
			} else if(bmi < 25){
				
				System.out.println("Normal weight. Be consistent with your check-ups!");
				
			}else if(bmi < 30){
				
				System.out.println("Overweight. Consult with a medical professional!");
				
			}else if(bmi < 35){
				
				System.out.println("Obese. Seek medical Guidance!");
				
			} else{
				
				System.out.println("Severely obese. Please seek medical help IMMEDIATELY! ");
			}			
					
			
		}while(repeat == 'Y' || repeat == 'y');
	
		
	}
	
	public static int getUnitChoice(Scanner scanner){ 
		int choice;
		
		
		while(true){
			System.out.println("Select a preferred unit:\n"
					+ "1. Metric (kg, m)\n"
					+ "2. Imperial (1bs, in)\n"
					+ "Please select either option 1 or option 2");
			 if(scanner.hasNextInt()){
				 choice = scanner.nextInt();
				 if(choice == 1 || choice == 2){
					 
					 break;
				 }else{
					 
					 System.out.println("Invalid choice. Please enter either 1 or 2");
				 }
					 
				 }else{
					 System.out.println("Invalid input. Please enter a number(1 or 2)");
					 scanner.next();
				 }
				 
				 
				 
			 }
		
		
		return choice;
	}
	
	public static double getvalidInput(Scanner scanner, String prompt, double min, double max){
		double value;
		
		while(true){
			System.out.println(prompt);
			
			if(scanner.hasNextDouble()){
				value = scanner.nextDouble();
				
				   if(value >= min && value <= max){
					break;
					}else{
						System.out.printf("Please enter a value between %.1f and %.1f\n", min, max);
					}
			}else{
					System.out.println("Invalid input.Please enter a value");
					scanner.next();
				}
			}
			
		
		
		return value;
	}
	public static double calculateBMI(int unitChoice,double weight,double height){
		double totalBMI;
		
		if(unitChoice ==1){
			totalBMI = weight/(height*height);
		}else{
			totalBMI = (703 * weight)/(height/height);
		}
		
		return totalBMI;
	}
}