package Demo;
import java.util.function.Predicate;

public class Functional_predicateandtestmethod {
	public static void main(String[] args) {
		Predicate<Integer> result = marks -> marks >= 40;
		System.out.println("Studnt 1 " + result.test(30));
		System.out.println("Studnt 2 " + result.test(90));	
	}
}
