package main.com.tyss;

public class Calculator {
	public int add(int a, int b) {
        return a + b;
	}
	public int sub(int a, int b) {
        return a - b;
	}
	public int mul(int a, int b) {
        return a * b;
	}
	public int div(int a, int b) {
        return a / b;
	}
	public String hi(String str)
	{
		return "hello";
	}
	public boolean isPositive(int number) {
	    return number > 0;
	}
	public int factorial(int input) 
	{
		int fact=1;
		for(int i=1;i<input;i++)
		{
			fact=fact*i;
		}
		return fact;
	}
	public boolean isEven(int a) {
		boolean ans  = (a%2==0) ? true:false;
		// TODO Auto-generated method stub
		return ans;
	}

}
