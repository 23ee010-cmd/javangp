package oopbasics;
	class Outer{
		void outMeth() {
			System.out.println("Outer class method");
		}
		class Inner{
			void inmeth() {
				System.out.println("inner class method");
			}
			static void staticMeth () {
				System.out.println("inner class static method");
			}
	}
	public class Nested {
		public static void main(String[] args) {
			Outer out = new Outer();
			out.outMeth();
			Outer.Inner in=new Outer().new Inner();
			in.inmeth();
		}
	}
	}
