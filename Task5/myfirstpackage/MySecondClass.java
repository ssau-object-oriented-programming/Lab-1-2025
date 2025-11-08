package myfirstpackage;

public class MySecondClass {
    private int adam;
    private int eve;
    
    public MySecondClass(int adam, int eve) {
        this.adam = adam;
        this.eve = eve;
    }
    
    public int getAdam() {
        return adam;
    }
    
    public int getEve() {
        return eve;
    }
    
    public void setAdam(int adam) {
        this.adam = adam;
    }
    
    public void setEve(int eve) {
        this.eve = eve;
    }
    
    public int multiply() {
        return adam * eve;
    }
}
