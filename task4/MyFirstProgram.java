class MyFirstClass {
	 public static void main(String[] s) {
		MySecondClass o = new MySecondClass (0, 0);   
    int i, j;
    for (i = 1; i <= 8; i++) {
        for(j = 1; j <= 8; j++) {
            o.setNumber1(i);
            o.setNumber2(j);
            System.out.print(o.action());
            System.out.print(" ");
        }
        System.out.println();
    };
	}
}
 class MySecondClass {
 
    private int x;
    private int y;
  
    public MySecondClass(int x, int y) {
        this.x = x;
        this.y = y;
    }
   
    public int getNum1() {
        return x;
    }
    
    public int getNum2() {
        return y;
    }

    public void setNumber1(int x) {
        this.x = x;
    }
    
    public void setNumber2(int y) {
        this.y = y;
    }
    
    public int action() {
        return x + y;
    }
    
}