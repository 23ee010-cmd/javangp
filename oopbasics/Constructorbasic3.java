package oopbasics;
public class Constructorbasic3 {
	int roll;
	String name;
	 Constructorbasic3(){
		 System.out.println("default constructor");
	 }
		 Constructorbasic3	(int roll,String name){
			 this();
			 this.roll=roll;
			 this.name=name;
		 }
		 void meth() {
			 System.out.println(this);
		     this.disp(this);
		 }
		 void disp(Constructorbasic3 i) {
			System.out.println(i);
			System.out.println(roll+" :"+name);
		}
		public static void main(String[] args) {
			 Constructorbasics a= new Constructorbasics(13,"guna");
			System.out.println(a);
			a.disp();
	}
}
