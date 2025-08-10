package oopbasics;

public class Constructorbasic2 {
	int roll;
	String name;
	 Constructorbasic2	(){
		System.out.println("default");
	 }
	 Constructorbasic2	(int r,String n){
		 roll=r;
		 name=n;
	 }
	 Constructorbasic2	(String n,int r){
		 roll=r;
		 name=n;
	 }
	 void disp() {
			System.out.println("name:"+name+"    \nroll:"+roll);
		}
		public static void main(String[] args) {
			 Constructorbasic2 a= new Constructorbasic2(13,"guna");
			 Constructorbasic2 b=new Constructorbasic2();
			 Constructorbasic2 c=new  Constructorbasic2(18,"ishu");
			 Constructorbasic2 d=new  Constructorbasic2(20,"janani");
			 a.disp();
			 b.disp();
	
		}
			// TODO Auto-generated method stub

		}


