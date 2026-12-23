package Demo;
@FunctionalInterface
interface Message{
	void show();
}
public class Functional_Interface {
	public static void main(String [] args) {
		Message m=new Message() {
			public void show() {
				System.out.println("i am thoyajakshi");
			}
		};
		m.show();
	}
}
