class MyFirstClass {
	static void main(String[] s) {
		MySecondClass o = new MySecondClass(10, 10);
		int i, j;
		for (i = 1; i <= 8; i++) {
			for(j = 1; j <= 8; j++) {
				o.setX(i);
				o.setY(j);
				System.out.print(o.increase());
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}
class MySecondClass {
	private int x;
	private int y;

	MySecondClass(int x, int y) {
		this.x = x;
		this.y = y;
	}
	public void setX(int val) {
		this.x = val;
	}
	public int getX() {
		return x;
	}
	public void setY(int val) {
		this.y = val;
	}
	public int getY() {
		return y;
	}
	public int increase() {
		return x * y;
	}
}