package oopbasics;

public class Constructorbasics {
	int roll;
	String name;
	 Constructorbasics		(int r,String n){
		 roll=r;
		 name=n;
	 }
	 void disp() {
			System.out.println("name:"+name+"    \nroll:"+roll);
		}
		public static void main(String[] args) {
			 Constructorbasics a= new Constructorbasics(13,"guna");
			 Constructorbasics b=new Constructorbasics(07,"arun");
			 Constructorbasics c=new  Constructorbasics(18,"ishu");
			 Constructorbasics d=new  Constructorbasics(20,"janani");
			 a.disp();
	
		}
			// TODO Auto-generated method stub

		}


