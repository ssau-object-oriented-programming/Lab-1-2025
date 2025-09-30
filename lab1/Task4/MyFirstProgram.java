class MyFirstClass {
    public static void main(String[] s) {
        MySecondClass o = new MySecondClass(18, 33);
        int i, j;
        for (i = 1; i <= 8; i++) {
            for (j = 1; j <= 8; j++) {
                o.setFirstNumber(i);
                o.setSecondNumber(j);
                System.out.print(o.sumOfNumbers());
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}

class MySecondClass {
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