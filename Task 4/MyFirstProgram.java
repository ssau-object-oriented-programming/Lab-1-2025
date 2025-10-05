class MyFirstClass {
	public static void main(String[] s) {
		MySecondClass o = new MySecondClass(0, 0);
		for (int i = 1; i <= 8; i++) {
			for(int j = 1; j <= 8; j++) {
				o.set_a(i);
				o.set_b(j);
				System.out.print(o.summ());
				System.out.print(" ");
			}
		System.out.println();
		}
	}
}

class MySecondClass {
	private int a;
	private int b;

	public MySecondClass(int a, int b) {
		this.a = a;
		this.b = b;
	}

	public int summ() {
		return this.a + this.b;
	}

	public void set_a(int a) {
		this.a = a;
	}

	public void set_b(int b) {
		this.b = b;
	}

	public int get_a() {
		return this.a;
	}

	public int get_b() {
		return this.b;
	}
}