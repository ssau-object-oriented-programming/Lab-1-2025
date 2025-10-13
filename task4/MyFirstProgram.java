class MyFirstClass{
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
class MySecondClass{
	private int first_n; 
	private int second_n;
	public void setNumber1(int first_n){
		this.first_n = first_n;
	}
	public void setNumber2(int second_n){
		this.second_n = second_n;
	}
	public MySecondClass(int first_n, int second_n){
		this.first_n = first_n;
		this.second_n = second_n;
	}
	int getFirst() {
 		return first_n;
 	}
 	int getSecond() {
  		return second_n;
 	}
	public int toMethod() {
		return 2*first_n-second_n;
	}
}