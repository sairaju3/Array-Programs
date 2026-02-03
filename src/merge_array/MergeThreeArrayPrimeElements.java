package merge_array;

public class MergeThreeArrayPrimeElements 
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
		int count =0;
		for(int i = 1 ;i<=ele;i++)
		{
			if(ele%i==0)
				count++;
		}
		return count==2;
	}
	
	public static int countPrimeElements(int [] arr)
	{
		int count =0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(checkPrime(arr[i]))
				count++;
		}
		return count;
	}
	
	public static int[] mergeArrayPrimeElements(int []a,int[] b,int[]c,int totalSize)
	{
		int index = 0;
		int [] d = new int[totalSize];
		
		for(int i = 0;i<=a.length-1;i++)
		{
			if(checkPrime(a[i]))
				d[index++]=a[i];
		}
		
		for(int i = 0;i<=b.length-1;i++)
		{
			if(checkPrime(b[i]))
				d[index++]=b[i];
		}
		
		for(int i = 0;i<=c.length-1;i++)
		{
			if(checkPrime(c[i]))
				d[index++]=c[i];
		}
		
		return d;
	}
	
	public static void main(String[] args) 
	{
		int[] a = {10, 5, 6, 8};
		int[] b = {2, 9, 5};
		int[] c = {7, 9, 12, 4};
		
		System.out.println("First Array");
		printElements(a);
		System.out.println("Second Array");
		printElements(b);
		System.out.println("Third Array");
		printElements(c);
		
		int totalCount = countPrimeElements(a)+countPrimeElements(b)+ countPrimeElements(c);
		
		if(totalCount>0)
		{
			int[] primeElements = mergeArrayPrimeElements(a, b, c, totalCount);
			System.out.println("Prime Elements Merged in a Single Array..");
			printElements(primeElements);
		}
		else
			System.out.println("No Prime elements in the given 3 arrays..");
	}
}
