class MyFirstClass {
    public static void main(String[] s) {
        MySecondClass o = new MySecondClass(0, 0);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for(j = 1; j <= 8; j++) {
                o.setX(i);
                o.setY(j);
                System.out.print(o.sumOfSquares());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

class MySecondClass {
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