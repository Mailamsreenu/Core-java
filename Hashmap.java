package over;
import java.util.*;
public class Hashmap {
	public static void main(String[] args) {
	Map<Integer,String> s=new HashMap<>();
	s.put(101,"chandu");
	s.put(102, "gokul");
	s.put(103,"sreenu");
	System.out.println(s.get(101));
	System.out.println(s.containsKey(102));
	System.out.println(s.containsValue("sreenu"));
	System.out.println(s.size());
	s.remove(103);
	System.out.println(s);
	}
}