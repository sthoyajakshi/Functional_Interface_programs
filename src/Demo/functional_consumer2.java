package Demo;
import java.util.function.Consumer;
public class functional_consumer2 {
	public static void main(String [] args) {
		Consumer<String> s=name -> System.out.println("Name: " +name);
		s.accept("X Y Z");
		Consumer<Integer> m=marks -> System.out.println("Marks: " +marks);
		s.accept("85");
	}
}
