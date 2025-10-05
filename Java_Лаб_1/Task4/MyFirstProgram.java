class MyFirstClass{
	public static void main(String[] args) {
		MySecondClass o = new MySecondClass(0,0);
		int i, j;
		for (i = 1; i <= 8; i++) {
			for(j = 1; j <= 8; j++) {
				o.setField1(i);
				o.setField2(j);
				System.out.print(o.calcAdditionResult());
				System.out.print(" ");
			}
			System.out.println();
		}
	}
}

class MySecondClass{
    private int field1;
    private int field2;

	
    public MySecondClass(int field1, int field2){
	this.field1 = field1;
	this.field2 = field2;
    }
    

    public int calcAdditionResult(){
	return field1 + field2;
    }

    public int getField1(){
	return field1;
    }

    public void setField1(int field1){
	this.field1 = field1;
    }
	
    public int getField2(){
	return field2;
    }

    public void setField2(int field2){
	this.field2 = field2;
    }
}