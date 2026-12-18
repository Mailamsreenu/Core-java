package over;
class parent{
	int number=100;
	void display() {
		System.out.println("parent method");
		}
}
class child extends parent{
	int number=200;
	void show() {
		System.out.println(super.number);
		System.out.println(number);
		super.display();
		}
}
public class Parent{
	public static void main(String[] args) {
		child c=new child();
		c.show();
	
	}
}