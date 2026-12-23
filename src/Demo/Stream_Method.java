package Demo;
import java.util.stream.*;
public class Stream_Method {
	public static void main(String [] args) {
		Stream<String> s=Stream.of("java","react","flutter");
		s.forEach(System.out::println);
	}
}
