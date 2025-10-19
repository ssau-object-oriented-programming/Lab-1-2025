class MyFirstClass {
	public static void main() {    
		MySecondClass o = new MySecondClass(0,0);
   		int i, j;
  		for (i = 1; i <= 8; i++) {
        		for(j = 1; j <= 8; j++) {
            			o.setI(i);
            			o.setJ(j);
           			System.out.print(o.XOR());
            			System.out.print(" ");
        		}
        		System.out.println();
   		}
	}
}

class MySecondClass {
	private int i;
	private int j;
	public MySecondClass (int tempi, int tempj)			
	{
		this.i = tempi;
		this.j = tempj;
	}
	public int getI(){
		return this.i;
	}
	public int getJ(){
		return this.j;
	}
 

	public void setI(int i){
		this.i = i;
	}

	public void setJ(int j){
		this.j = j;
	}

	public int XOR(){
		return i^j;
	}


}