package over;
interface Calculater{
	double add();
	double sub();
	double mul();
}
class Cal implements Calculater{
	public	void add(double a,double b) {
	System.out.println(a+b);
}
	public void sub(double c,double d) {
		System.out.println(c-d);
	}
	public void mul(double e,double f) {
		System.out.println(e*f);
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
	}
	public double mul() {
		return 0;
	}
	
}

public class Calc {
	public static void main(String[]args) {
		Cal c=new Cal();
		c.add(5,5);
		c.sub(10,5);
		c.mul(2,3);
	}

}
