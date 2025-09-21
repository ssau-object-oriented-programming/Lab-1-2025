class MyFirstClass {
	public static void main(String[] args) {
		MySecondClass o = new MySecondClass(30, 10);{
				int i, j;
    			for (i = 1; i <= 8; i++) {
        			for(j = 1; j <= 8; j++) {
            			o.setNumber1(i);
						o.setNumber2(j);
            			System.out.print(o.toMethod());
            			System.out.print(" ");
        		}
       	 		System.out.println();
			}
		}
	}
}
public class MySecondClass {
	private int Number1; 
	private int Number2;
	public void setNumber1(int Number1){
		this.Number1 = Number1;
	}
	public void setNumber2(int Number2){
		this.Number2 = Number2;
	}
	public MySecondClass(int Number1, int Number2){
		this.Number1 = Number1;
		this.Number2 = Number2;
	}
	int getFirst() {
 		return Number1;
 	}
 	int getSecond() {
  		return Number2;
 	}
	public int toMethod() {
		return Number1*Number2;
	}
}