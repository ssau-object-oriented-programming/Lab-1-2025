class MyFirstClass{
	public static void main(String[] s){
		MySecondClass msc = new MySecondClass(0,0);
		for(int i = 0; i <= 8; i++){
			for(int j = 0; j <= 8; j++){
				msc.setArguments(i,j);
				System.out.print(msc.calc()+ " ");
			}
			System.out.println("");
		}
	}
}

class MySecondClass{

	private int arg1, arg2;

	public MySecondClass(int arg1, int arg2) {
        	this.arg1  = arg1;
        	this.arg2 = arg2;
    	}
    
    	public void setArguments(int value1, int value2) {
        	arg1 = value1;
        	arg2 = value2;
    	}
    
    	public int getArg1() {
        	return arg1;
    	}
    
    	public int getArg2() {
        	return arg2;
    	}
    
    	public int calc() {
        	return (arg1 + arg2)*arg2;
    	}
}