class MyFirstClass {
	public static void main(String[] args) {
	MySecondClass o = new MySecondClass(30, 15);
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.setOne(i);
            o.setTwo(j);
            System.out.print(o.multiply());
            System.out.print(" ");
        }
        System.out.println();
    }
}
}

class MySecondClass {
	private int one;
	private int two;
    
	public MySecondClass(int one, int two) {
		this.one = one;
		this.two = two;
	}
	public int getOne() {
		return one;
	}
	public void setOne(int value) {
		this.one = value;
	}
	public int getTwo() {
		return two;
	}
	public void setTwo(int value) {
		this.two = value;
	}
	public int multiply() {
		return one * two;
	}
}