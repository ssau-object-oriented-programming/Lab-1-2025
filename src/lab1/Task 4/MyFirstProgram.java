class MyFirstClass {
	public static void main(String[] s){
		MySecondClass o = new MySecondClass();
		int i, j;
		for (i = 1; i <= 8; i++) {
			for(j = 1; j <= 8; j++) {
				o.setOne(i);
				o.setTwo(j);
				System.out.println(o.sum());
				System.out.println(" ");
			}
		System.out.println();
		}
	}
}

class MySecondClass{
	private int one;
	private int two;
	
	public MySecondClass(){
		one = 0;
		two = 0;
	} 

	public void getOne(){
		System.out.println(one);
	}

	public void getTwo(){
		System.out.println(two);
	}
	
	public void setOne(int one){
		this.one = one;
	}

	public void setTwo(int two){
		this.two = two;
	}

	public int sum(){
		return one+two;
	}
}
