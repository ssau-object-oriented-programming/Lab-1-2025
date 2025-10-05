class MyFirstClass {
    public static void main(String[] args) {
        MySecondClass o = new MySecondClass(0, 0);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for(j = 1; j <= 8; j++) {
                o.setFirstNum(i); 
                o.setSecondNum(j); 
                System.out.print(o.mult());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

class MySecondClass {
    private int firstNum;
    private int secondNum;

    public int getFirstNum() {
        return firstNum;
    }
    
    public void setFirstNum(int firstNum) {
        this.firstNum = firstNum;
    }
    
    public int getSecondNum() {
        return secondNum;
    }
    
    public void setSecondNum(int secondNum) {
        this.secondNum = secondNum;
    }

    public MySecondClass(int firstNum, int secondNum) {
	this.firstNum = firstNum;
	this.secondNum = secondNum;
    }

    public int mult(){
	return firstNum * secondNum;
    }
}
