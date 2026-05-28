//Assignment-2 : (((((10*3)+2)*4)-4)/2)
package package1;

public class arithmatic3 
{
	public int multi(int a, int b)
	{
		int c;
		c=a*b;
		System.out.println("a * b = "+c);
		return c;
	}
	public int sum(int x,int y)
	{
		int z;
		z=x+y;
		System.out.println("x+y= "+z );
		return z;
	}
	public int sub(int a1, int a2)
	{
		int a3;
		a3=a1-a2;
		System.out.println("a1 - a2 = "+a3);
		return a3;
	}
	public void div (int x1, int y1)
	{
		int z1;
		z1=x1/y1;
		System.out.println("result is "+z1);
	}
	public static void main(String[] args) 
	{
		arithmatic3 ob=new arithmatic3();
		int multiResult=ob.multi(10,3);
		int sumResult=ob.sum(multiResult, 2);
		int multiResult1=ob.multi(sumResult, 4);
		int subResult=ob.sub(multiResult1, 4);
		ob.div(subResult, 2);
		
		
	}

}
