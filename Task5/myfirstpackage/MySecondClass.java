package myfirstpackage;

public class MySecondClass {
    private int one;
    private int two;
    public MySecondClass(int one, int two) {
        this.one = one;
        this.two = two;
    }
    public int getOne() {
        return one;
    }
    public void setOne(int value) {
        this.one = value;
    }
    public int getTwo() {
        return two;
    }
    public void setTwo(int value) {
        this.two = value;
    }
    public int multiply() {
        return one * two;		
    }
}