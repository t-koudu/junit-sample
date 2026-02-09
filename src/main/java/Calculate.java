
public class Calculate {
	public static void main(String[] args) {
		String result = calculate(new ConsoleReader(),new Adapter());
		System.out.println("計算結果は" + result +"です。");
	}

	public static String calculate(Reader reader, Target target) {
		String input = reader.read();
		String[] inputs = input.split(" ");
		return switch (inputs[1]) {
				case "+" -> target.addition(inputs[0], inputs[2]);
				case "-" -> target.subtraction(inputs[0], inputs[2]);
				case "*" -> target.multiplication(inputs[0], inputs[2]);
				case "/" -> target.division(inputs[0], inputs[2]);
				default -> throw new IllegalArgumentException("Unexpected value: " + inputs[1]);
			};
	}
}
