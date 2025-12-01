package myfirstpackage;

public class MySecondClass{
    private int one;
    private int two;

    public MySecondClass(){
        one = 0;
        two = 0;
    }

    public void getOne(){
        System.out.println(one);
    }

    public void getTwo(){
        System.out.println(two);
    }

    public void setOne(int one){
        this.one = one;
    }

    public void setTwo(int two){
        this.two = two;
    }

    public int sum(){
        return one+two;
    }
}