package main.java;

import java.math.BigDecimal;

public class Adapter implements Target {

	@Override
	public String addition(String a, String b) {
		BigDecimal adaptee = new BigDecimal(a);
		return (adaptee.add(new BigDecimal(b))).toString();
	}

	@Override
	public String subtraction(String a, String b) {
		BigDecimal adaptee = new BigDecimal(a);
		return (adaptee.subtract(new BigDecimal(b))).toString();
	}

	@Override
	public String multiplication(String a, String b) {
		BigDecimal adaptee = new BigDecimal(a);
		return (adaptee.multiply(new BigDecimal(b))).toString();
	}

	@Override
	public String division(String a, String b) {
		BigDecimal adaptee = new BigDecimal(a);
		return (adaptee.divide(new BigDecimal(b))).toString();
	}
}

