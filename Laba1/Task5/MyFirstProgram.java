import myfirstpackage.MySecondClass;
class MyFirstClass {
	public static void main() {    
		MySecondClass o = new MySecondClass(0,0);
   		int i, j;
  		for (i = 1; i <= 8; i++) {
        		for(j = 1; j <= 8; j++) {
            			o.setI(i);
            			o.setJ(j);
           			System.out.print(o.XOR());
            			System.out.print(" ");
        		}
        		System.out.println();
   		}
	}
}

