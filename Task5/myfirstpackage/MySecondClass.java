package myfirstpackage;

public class MySecondClass {
	private int firstNumber;
	private int secondNumber;

	public MySecondClass (int num1, int num2){
		this.firstNumber = num1;
		this.secondNumber = num2;
	}

	// Геттеры
	public int getFirstNumber() { return firstNumber; }
	public int getSecondNumber() { return secondNumber; }

	// Сеттеры
	public void setFirstNumber(int val) { this.firstNumber = val; }
	public void setSecondNumber(int val) { this.secondNumber = val; }

	// Метод сложения
	public int Summma(){
		return firstNumber + secondNumber;
	}	
}

	






