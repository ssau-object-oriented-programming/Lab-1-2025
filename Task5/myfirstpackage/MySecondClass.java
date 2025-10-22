package myfirstpackage;

public class MySecondClass {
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