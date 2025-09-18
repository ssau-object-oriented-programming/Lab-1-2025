package myfirstpackage;

public class MySecondClass {
    private int x;
    private int y;
    
    public MySecondClass(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void setX(int value) {
        x = value;
    }
    
    public void setY(int value) {
        y = value;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int sumOfSquares() {
        return x * x + y * y;
    }
}
