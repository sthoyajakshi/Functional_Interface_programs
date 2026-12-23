package Demo;
import java.util.stream.*;
public class Stream_generate {
	public static void main(String [] args) {
		Stream.generate(()->"java")
		.limit(5)
		.forEach(System.out::println);
	}
}
