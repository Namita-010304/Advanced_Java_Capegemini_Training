package main.com.tyss;


import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;


public class CalculatorTest 
{
	Calculator calc;
	@BeforeEach
	
	void setup()
	{
		Calculator calc = new Calculator(); 
	}
	@Test
    public void testAdd() {
       // Calculator calc = new Calculator();
        Assertions.assertEquals(5, calc.add(2, 3));
    }
	@Test 
	public void testSub()
	{
		//Calculator cal = new Calculator();
		Assertions.assertEquals(10,calc.sub(15,5)); 
	}
	@Test 
	public void testMul() 
	{
		//Calculator cal = new Calculator();
		Assertions.assertEquals(75,calc.mul(15,5)); 
	}
	@Test 
	public void testDiv()
	{
		//Calculator cal = new Calculator();
		Assertions.assertEquals(3,calc.div(15,5)); 
	}
	@Test
	public void testString() 
	{
		//Calculator calc = new Calculator();
		Assertions.assertEquals("hello",calc.hi("hello"));
	}
	@Test 
	public void testBoolean()
	{  
		//Calculator calc = new Calculator();
		Assertions.assertTrue(calc.isPositive(10)); 
	} 
	@Test
	 public void testException() 
	 {
		// Calculator calc = new Calculator();
		Assertions.assertThrows(ArithmeticException.class , ()->  { 
			
								calc.div(10,0) ;	
								});
	 }
	@Test  
	 public void testNull() 
	 {
//		 Calculator calc = new Calculator();
		Assertions.assertNull(calc.add(12, 1));
	 } 
	@Test 
	 public void testNotNull() 
	 {  
		Assertions.assertNotNull(calc.add(12, 1));
	 }  
	 
	
	@ParameterizedTest
	@CsvSource
	({
		"0 , 1",
		"1 , 1",
		"5, 120",
		"3 , 7",
		"5 , 26"
	})
	
	public void testFactorialParameterized(int input , int expected)
	{
		Assertions.assertEquals(input,calc.factorial(input));
	}  
	
	// Parameterized Tests with CSV Source

	
 
	// Parameterized Tests with Method Source
	@ParameterizedTest
	@MethodSource("provideDivisionTestCases")                           //.........i.........
	public void testDeivisionMethodSource(int a , int b , int expected)
	{
		Assertions.assertEquals(expected, calc.div(a, b));
	}
	private static Stream<Arguments>provideDivisionTestCases()           // ........i.........
	{
		return Stream.of(Arguments.of(20,4,5),
							Arguments.of(0,40,75),
							Arguments.of(21,41,51),
							Arguments.of(2,14,15)
							);
	}
	

    // Parameterized Tests with Value Source
	@ParameterizedTest
	@ValueSource(ints = {2,3,4,5})
	public void testEven(int a )
	{
		Assertions.assertTrue(calc.isEven(a));
	}
	
	
	   // Parameterized Tests with CSV File Source
	   @ParameterizedTest
	   @CsvFileSource(files = "test-data/add.csv", numLinesToSkip = 1) 
	   public void simpleAddTest(int a, int b, int expected)
	   { 
	       System.out.println("SImple @CsvFileSource test: " + a+ " + " + b);
	       Assertions.assertEquals(expected, calc.add(a, b));
	   }
	 
}
