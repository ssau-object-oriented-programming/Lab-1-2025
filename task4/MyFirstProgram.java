class MyFirstClass {
	public static void main(String[] s){
		MySecondClass myclass = new MySecondClass(1,1);
    		int i, j;
    		for (i = 1; i <= 8; i++) {
        		for(j = 1; j <= 8; j++) {
            			myclass.setFirst(i);
            			myclass.setSecond(j);
            			System.out.print(myclass.multiply());
            			System.out.print(" ");
        		}
        	System.out.println();
    		}


	}
}
class MySecondClass {
	private int first;
	private int second;

	public void setFirst(int first) {this.first = first;}
	public void setSecond(int second) {this.second = second;}
	public int getFirst() {return first;}
	public int getSecond() {return second;}
	
	public int multiply() {return first*second;}

	public MySecondClass(int first, int second) {
		this.first = first;
		this.second = second;
	}
}







