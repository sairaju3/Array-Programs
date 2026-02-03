package merge_array;

public class MergePrimeElements 
{
	public static void printElements(int[] arr) 
	{
		System.out.print("[");
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if(i==arr.length-1)
				System.out.print(arr[i]);
			else
				System.out.print(arr[i] + ",");
		}
		System.out.println("]");
	}
	
	public static boolean checkPrime(int ele)
	{
		int count = 0;
		for(int i =1;i<=ele;i++)
		{
			if(ele%i==0)
				count++;
		}
		return count==2;
	}
	
	public static int countPrimeElements(int a[])
	{
		int count=0;
		for(int i =0;i<=a.length-1;i++)
		{
			if(checkPrime(a[i]))
				count++;
		}
		return count;
	}
	
	public static int[] mergePrimeElements(int []a ,int []b,int totalCount)
	{
		int c [] = new int[totalCount];
		int index =0;
		for(int i =0;i<=a.length-1;i++)
		{
			if(checkPrime(a[i]))
				c[index++]=a[i];
		}
		
		for(int i = 0;i<=b.length-1;i++)
		{
			if(checkPrime(b[i]))
				c[index++]=b[i];
		}	
		return c;
	}
	
	public static void main(String[] args) 
	{
		int a [] = {1,3,5,4,6};
		int b [] = {2,9,10,13};
		
		int totalPrimeCount = countPrimeElements(a)+ countPrimeElements(b);
		
		System.out.println("First Array");
		printElements(a);
		System.out.println("Second Array");
		printElements(b);
		
		if(totalPrimeCount>0)
		{
			int [] primeMergedElements = mergePrimeElements(a, b, totalPrimeCount);
			System.out.println("Prime Elements from the two Arrays..");
			printElements(primeMergedElements);					
		}
		else
			System.out.println("No Prime Elements...");
	}
}
