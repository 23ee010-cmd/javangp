package basicsofmethod;
import java.util.Scanner;
public class withoutParameter {
static Scanner sc=new Scanner (System.in);
void aravind() {
	
	System.out.println("enter the two inputs");
	int n1=sc.nextInt();
	int n2=sc.nextInt();
	System.out.println("the sum:"+(n1+n2));
}
void guna(float n1,float n2) {
	float res=n1*n2;
	System.out.println("the product:"+res);

}
    int hari(int n1,int n2,int n3) {
	int b =n1-n2-n3;
	return b;
}
int miru(int n1,int n2) {
	int g=n1*n2;
    return g;
}
public static void main(String[] args) {
	withoutParameter c=new withoutParameter();
	c.aravind();
	float f1=sc.nextInt();
	c.guna(2,f1);
	int n3=sc.nextInt();
	float res=c.hari(9,9,n3);
	System.out.println("diff:"+res);
	int h=c.miru(0, 8);
	System.out.println("pro:"+h);
}
}
