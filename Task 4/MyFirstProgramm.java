class MyFirstClass {
public static void main(String[] s){
MySecondClass o = new MySecondClass();
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.setNumberA(i);
            o.setNumberB(j);
            System.out.print(o.summ());
            System.out.print(" ");
        }
        System.out.println();
    }
}
}

class MySecondClass{
	private int numberA, numberB;

	MySecondClass(){this.numberA = 0; this.numberB = 0; } // Конструктор по умолчанию

	MySecondClass(int number1, int number2){this.numberA = number1; this.numberB = number2;} // Конструктор с 2 параметрами
	
	public int getNumberA(){return this.numberA;}

	public int getNumberB(){return this.numberB;}
	
	public void setNumberA(int number){this.numberA = number;}

	public void setNumberB(int number){this.numberB = number;}

	public int summ(){return this.numberA + this.numberB;}
}
	
