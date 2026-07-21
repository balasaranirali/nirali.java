class Counter_demo
{
	static int count=0;
	Counter_demo()
	{
		count++;
		System.out.println(count);
	}
	public static void main(String args[])
	{
		Counter_demo C1=new Counter_demo();
		Counter_demo C2=new Counter_demo();
		Counter_demo C3=new Counter_demo();
	}
}