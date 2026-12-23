package Demo;
import java.util.function.Predicate;
public class functional_predicateinterface {
	public static void main(String[] args) {
		Predicate<Integer> CheckEven = n -> n % 2 == 0;
		System.out.println(CheckEven.test(10));
		System.out.println(CheckEven.test(31));
	}
}
