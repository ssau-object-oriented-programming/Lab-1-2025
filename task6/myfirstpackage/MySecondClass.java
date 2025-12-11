package myfirstpackage;
public class MySecondClass {
 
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