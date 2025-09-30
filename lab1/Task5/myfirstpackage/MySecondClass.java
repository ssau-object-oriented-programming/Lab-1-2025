package myfirstpackage;

public class MySecondClass {
    private int firstNum;
    private int secondNum;

    public MySecondClass(int firstNum, int secondNum) {
        this.firstNum = firstNum;
        this.secondNum = secondNum;
    }

    public int getFirstNumber() {
        return firstNum;
    }

    public int getSecondNumber() {
        return secondNum;
    }

    public void setFirstNumber(int firstNum) {
        this.firstNum = firstNum;
    }

    public void setSecondNumber(int secondNum) {
        this.secondNum = secondNum;
    }

    public int sumOfNumbers() {
        return firstNum + secondNum;
    }
}