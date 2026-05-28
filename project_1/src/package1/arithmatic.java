//(10+2)(10-2)=?
package package1;

public class arithmatic //piller 1
{
	public int sum(int a,int b) 
	{
		int c;
		c=a+b;
		System.out.println("sum of a + b = "+c);
		return c;	
	}
		

	
	public int sub(int x,int y)
	{
		int z;
		z=x+y;
		System.out.println("subtraction of x - y = "+z);
		return z;
	}
	public void multi(int a1, int a2)
	{
		int a3;
		a3=a1*a2;
		System.out.println("result is "+a3);
		
	}
	public static void main(String[] args)  //piller 2
	{
		arithmatic ob=new arithmatic(); //piller 3
		int sumResult=ob.sum(10,2); //piller 4(calling sum method and storing the result)
		int subResult=ob.sub(10, 2);//piller 4(calling sub method and storing the result)
		ob.multi(sumResult,subResult);	//piller 4 (calling the multi method)	
		
	}

}
