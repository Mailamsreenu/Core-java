package over;
import java.util.ArrayList;
public class Arr{
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("chandan");
		s.add("sreenu");
		s.add("gokul");
		s.add("chandu");
		System.out.println("student"+s);
		System.out.println(s.get(0));
		s.set(1,"kiran");
		System.out.println("student"+s);
		s.remove("chandan");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is sreenu present"+s.contains("sreenu"));
	}
}
