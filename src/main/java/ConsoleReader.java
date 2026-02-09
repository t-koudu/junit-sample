

import java.util.Scanner;
import java.util.regex.Pattern;

public class ConsoleReader implements Reader{
	private static Pattern PATTERN = Pattern.compile("[+-]?\\d+(\\.\\d+)?");

	@Override
	public String read() {
		// 入力
		String input;
		boolean isFinish = false;
		try (Scanner scan = new Scanner(System.in)) {
			do {
				System.out.println("計算式を入力してください。例）1 + 1 ");
				input = scan.nextLine();
				if (!validate(input)) {
					System.out.println("入力内容が間違っています。数字、半角スペース、計算方法（+-*/）、半角スペース、数字で入力して下さい。");
					continue;
				}
				isFinish = true;
			} while (!isFinish);
		}
		return input;
		// ["12.3","-","15.2"]
	}

	private boolean validate(String input) {
		String[] inputs = input.split(" ");
		if (inputs.length != 3) {
			return false;
		}
		// 左辺と右辺に数字が入力されていない場合
		if (!isNumber(inputs[0]) || !isNumber(inputs[2])) {
			return false;
		}
		return true;
	}

	private boolean isNumber(String str) {
		return PATTERN.matcher(str).matches();
	}

}
