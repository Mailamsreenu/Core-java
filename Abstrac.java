package over;
abstract class Animal1{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Dog1 extends Animal1{
	@Override
	void sound(){
		System.out.println("Dog barks");
	}
}
class Cat1 extends Animal1{
	@Override
	void sound() {
		System.out.println("Cat meows");
	}
}

public class Abstrac {
	public static void main(String[] args) {
		Dog1 a=new Dog1();
		a.sound();
		a.eat();
		Cat1 c=new Cat1();
		c.sound();
		
	}

}
