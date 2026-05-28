//Assignment-1 : (((((10+2)+2)-2)*2)/2)
package package1;

public class arithmatic2 
{
	public int sum(int a, int b)
	{
		int c;
		c=a+b;
		System.out.println("a + b = "+c);
		return c;
	}
	public int sub (int x, int y)
	{
		int z;
		z=x-y;
		System.out.println("x-y= "+z );
		return z;		
	}
	public int multi(int a1, int a2)
	{
		int a3;
		a3=a1*a2;
		System.out.println("a1 X a2 = "+a3);
		return a3;
	}
	public void div(int x1, int y1)
	{
		int z1;
		z1=x1/y1;
		System.out.println("result is "+z1);
	}
	public static void main(String[] args) 
	{
		arithmatic2 ob=new arithmatic2();
		int sumReslut1=ob.sum(10, 2);
		System.out.println(sumReslut1);//simply to check the syso here
		int sumResult2=ob.sum(sumReslut1,2);
		int subResult=ob.sub(sumResult2, 2);
		int multiResult=ob.multi(subResult, 2);
		ob.div(multiResult, 2);
		
		
	}

}
