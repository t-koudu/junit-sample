package test.java;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;

import main.java.Adapter;

public class AdapterTest {

	@Test
	public void additionTest() {
		Adapter adapter =new Adapter();
		assertEquals("15", adapter.addition("5", "10"));
		assertEquals("10", adapter.addition("0", "10"));
		assertEquals("5", adapter.addition("5", "0"));
		assertEquals("0", adapter.addition("0", "0"));
	}

	@Test
	public void subtractionTest() {
	}

	@Test
	public void multiplicationTest() {
	}

	@Test
	public void divisionTest() {
	}

}
