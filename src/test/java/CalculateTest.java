package test.java;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;

import org.junit.Test;

import main.java.Calculate;

public class CalculateTest {

	@Test
	public void testMainPlus() throws Exception{
        // 標準出力の内容をテスト(1)
        StandardOutputStream out = new StandardOutputStream();
        System.setOut(out);
        Calculate.main(new String[]{"1 + 1"});
        assertEquals("1 + 1 の計算結果は2です。" , out.readLine());

        System.out.println( out.readLine());
        System.setOut(null);
	}
	
	@Test
	public void testMainMainasu() throws Exception{
        // 標準出力の内容をテスト(1)
        StandardOutputStream out = new StandardOutputStream();
        System.setOut(out);
        Calculate.main(new String[]{"2 - 1"});
        assertEquals("2 - 1 の計算結果は1です。" , out.readLine());

        System.out.println( out.readLine());
        System.setOut(null);
	}

	@Test
	public void testMainMultiplication() throws Exception{
        // 標準出力の内容をテスト(1)
        StandardOutputStream out = new StandardOutputStream();
        System.setOut(out);
        Calculate.main(new String[]{"10 * 10"});
        assertEquals("10 * 10 の計算結果は100です。" , out.readLine());

        System.out.println( out.readLine());
        System.setOut(null);
	}

	@Test
	public void testMainDivision() throws Exception{
        // 標準出力の内容をテスト(1)
        StandardOutputStream out = new StandardOutputStream();
        System.setOut(out);
        Calculate.main(new String[]{"10 / 10"});
        assertEquals("10 / 10 の計算結果は1です。" , out.readLine());

        System.out.println( out.readLine());
        System.setOut(null);
	}
	public class StandardOutputStream extends PrintStream {
	    private BufferedReader br = new BufferedReader(new StringReader(""));

	    public StandardOutputStream() {
	        super(new ByteArrayOutputStream());
	    }

	    /**
	     * 1行分の文字列を読み込む
	     * @return 改行を含まない文字。終端の場合はnull
	     */
	    public String readLine() {
	        String line = "";
	        try {
	            if ((line = br.readLine()) != null) return line;
	            br = new BufferedReader(new StringReader(out.toString()));
	            ((ByteArrayOutputStream) out).reset();
	            return br.readLine();
	        } catch (IOException e) {
	            throw new RuntimeException(e);
	        }
	    }
	}

}

