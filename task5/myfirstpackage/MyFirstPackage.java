package myfirstpackage;

public class MyFirstPackage {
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

    public MyFirstPackage(int firstNum, int secondNum) {
	this.firstNum = firstNum;
	this.secondNum = secondNum;
    }

    public int mult(){
	return firstNum * secondNum;
    }
}
