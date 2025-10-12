package myfirstpackage;

public class MySecondClass{
	private int numberA, numberB;

	public MySecondClass(){this.numberA = 0; this.numberB = 0; } // Конструктор по умолчанию

	public MySecondClass(int number1, int number2){this.numberA = number1; this.numberB = number2;} // Конструктор с 2 параметрами
	
	public int getNumberA(){return this.numberA;}

	public int getNumberB(){return this.numberB;}
	
	public void setNumberA(int number){this.numberA = number;}

	public void setNumberB(int number){this.numberB = number;}

	public int summ(){return this.numberA + this.numberB;}
}
