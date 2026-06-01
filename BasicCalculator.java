import java.util.Scanner;
public class BasicCalculator{
	
	static double result; 
	
	public static void main(String[] args){
		
		double number;
		
		double number2;
		double number3;
		
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("========================================"); 
		System.out.println("THIS IS A BASIC CALCULATOR");
		System.out.println("========================================");
		System.out.println("Enter = to see result");
		
			System.out.print("Enter a number: "); 
			number = scan.nextDouble();
			
			char operator = operators();
			
			System.out.print("Enter a number: ");
			number2 = scan.nextDouble();
			
			switch(operator){
			
			case '+':
			result = number + number2;
			break;
			
			case '-':
			result = number - number2;
			break;
			
			case '/':
			result = number / number2;
			break;
			
			case '*':
			result = number * number2;
			break;
			
			case '%':
			result = number % number2;
			break;
			
			case '^':
			result = Math.pow(number,number2);
			break;
			
			default: 
			System.out.println("Enter a valid Operator");
		}
	
			while(true){
			System.out.print("Do you want to continue calculation(y/n): ");
			String calculation = scan.next().toUpperCase();
			
			if (calculation.equals("N")){
				System.out.printf("The result of your calculation is %.2f",result);
				break; 
			}
			else{
			
			operators();
			
			System.out.print("Enter a number: ");
			number3 = scan.nextDouble();
			
			switch(operator){
			
			case '+':
			result += number3;
			break;
			
			case '-':
			result -= number3;
			break;
			
			case '/':
			result /= number3;
			break;
			
			case '*':
			result *= number3;
			break;
			
			case '%':
			result %= number3;
			break;
			
			case '^':
			result = Math.pow(result,number3);
			break;
			
			default: 
			System.out.println("Enter a valid Operator");
				}
			}
			
			
		}
	
	}
	
	static char operators(){

			Scanner scan = new Scanner(System.in);

			char operator;

			System.out.printf("%-15s%n","Operators");
			char[] operators = {'+', '-','/','*','%','^'};
			for(int i = 0; i < operators.length;i++){
				char characters = operators[i];
				
				System.out.printf("%5c%n",characters);
			}
			
			
			System.out.print("Enter an Operator: ");
			return scan.next().charAt(0);
	}

}