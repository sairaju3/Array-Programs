package sort_array;

import java.util.Arrays;
import java.util.Scanner;

public class Vpractise 
{
	public static int countEven(int [] arr)
	{
		int count = 0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	public static int countPos(int [] arr)
	{
		int count = 0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]>=0)
				count++;
		}
		return count;
	}
	
	public static int countPrime(int [] arr)
	{
		int count = 0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(checkPrime(arr[i]))
				count++;
		}
		return count;
	}
	
	public static boolean checkPrime(int num)
	{
		int count =0;
		for(int i=1;i<=num;i++)
		{
			if(num%i==0)
				count++;
		}
		return count ==2;
	}
	
	public static int[] copyEven(int [] arr)
	{
		int count = countEven(arr);
		int [] res = new int[count];
		int index =0;
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
			res[index++] = arr[i];
		}
		return res;
	}
	public static int[] copyPrime(int [] arr)
	{
		int count = countPrime(arr);
		int [] res = new int[count];
		int index =0;
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(checkPrime(arr[i]))
				res[index++] = arr[i];
		}
		return res;
	}
	
	public static void ascendingOrder(int [] arr)
	{
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
			{
				if(arr[i]>arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
				
			}
		}
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int [] arr = {1,11,3,4,5,1,4,2,13};
		System.out.println("Given array "+Arrays.toString(arr));
//		int totalEv = countEven(arr);
//		
//		if(totalEv>0)
//		{
//			int [] ev = copyEven(arr);
//			System.out.println("Even array "+Arrays.toString(ev));
//			ascendingOrder(ev);
//			System.out.println("sorted array "+Arrays.toString(ev));
//		}
//		else
//		{
//			System.out.println("No even elements");
//		}
		
		int totalPrime = countPrime(arr);
		
		if(totalPrime>0)
		{
			int [] pn = copyPrime(arr);
			System.out.println("Even array "+Arrays.toString(pn));
			ascendingOrder(pn);
			System.out.println("sorted array "+Arrays.toString(pn));
		}
		else
		{
			System.out.println("No even elements");
		}
		
	}

}
