class MyFirstClass {
	static void main(String[] s) {
	MySecondClass o = new MySecondClass(0, 0);
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.setFirstNumber(i);
            o.setSecondNumber(j);
            System.out.print(o.Summma());
            System.out.print(" ");
        }
        System.out.println();
    }
	}
}

class MySecondClass {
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

	






