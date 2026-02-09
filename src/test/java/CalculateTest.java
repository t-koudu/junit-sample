

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;                 // ✅ JUnit5
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class CalculateTest {
    @Mock
    Reader reader;

    @Mock
    Target target;

    @Test
	public void testCalculatePlus() throws Exception{
    	when(reader.read()).thenReturn("3 + 4");
    	when(target.addition("3", "4")).thenReturn("7");
    	// test
    	String result = Calculate.calculate(reader, target);
    	assertEquals("7",result);
	}
	
	@Test
	public void testCalculateMainasu() throws Exception{
    	when(reader.read()).thenReturn("5 - 4");
    	when(target.subtraction("5", "4")).thenReturn("1");
    	// test
    	String result = Calculate.calculate(reader, target);
    	assertEquals("1",result);
	}

	@Test
	public void testCalculateMultiplication() throws Exception{
    	when(reader.read()).thenReturn("5 * 4");
    	when(target.multiplication("5", "4")).thenReturn("20");
    	// test
    	String result = Calculate.calculate(reader, target);
    	assertEquals("20",result);
	}

	@Test
	public void testCalculateDivision() throws Exception{
    	when(reader.read()).thenReturn("10 / 2");
    	when(target.division("10", "2")).thenReturn("5");
    	// test
    	String result = Calculate.calculate(reader, target);
    	assertEquals("5",result);
	}

}

