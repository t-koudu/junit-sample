package main.java;

public class Calculate {
    public static void main(String[] args) {
		String input = args[0];
		String[] inputs = input.split(" ");
		Target target = new Adapter();
		try {
			String result = switch (inputs[1]) {
			case "+" -> target.addition(inputs[0], inputs[2]);
			case "-" -> target.subtraction(inputs[0], inputs[2]);
			case "*" -> target.multiplication(inputs[0], inputs[2]);
			case "/" -> target.division(inputs[0], inputs[2]);
			default -> throw new IllegalArgumentException("Unexpected value: " + inputs[1]);
			};
			System.out.println(input + " の計算結果は" + result + "です。");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
