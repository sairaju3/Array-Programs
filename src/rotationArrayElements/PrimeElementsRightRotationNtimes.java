package rotationArrayElements;

import java.util.Scanner;

public class PrimeElementsRightRotationNtimes 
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
		for(int i = 1;i<= ele;i++)
		{
			if(ele%i==0)
				count++;
		}
		return count==2;
	}
	
	public static int countPrimeElements(int [] arr)
	{
		int count =0;
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(checkPrime(arr[i]))
				count++;
		}
		return count;
	}
	
	public static int[] copyPrimeElements(int[] a,int[]b,int totalCount)
	{
		int [] c = new int[totalCount];
		int index =0;
		
		for(int i =0;i<=a.length-1;i++)
		{
			if(checkPrime(a[i]))
				c[index++]=a[i];
		}
		for(int i =0;i<=b.length-1;i++)
		{
			if(checkPrime(b[i]))
				c[index++]=b[i];
		}
		return c;
	}
	
	public static void rightRotate(int [] arr)
	{
		int temp = arr[arr.length-1];
		for(int i = arr.length-1;i>=1;i--)
		{
			arr[i]=arr[i-1];
		}
		arr[0] = temp;
	}
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
	
		int [] a = {1,2,3,4,5};
		int [] b = {6,7,8,9,10,11};
//		int [] a = {1,6,8,4,9};
//		int [] b = {6,15,8,9,10,12};
		
		System.out.println("First Array");
		printElements(a);
		System.out.println("Second Array");
		printElements(b);
		
		int totalSize= countPrimeElements(a)+countPrimeElements(b);
		if(totalSize>0)
		{
			int [] primeElements = copyPrimeElements(a, b, totalSize);
			System.out.println("Prime Elements from two Arrays...");
			printElements(primeElements);
			
			System.out.println("Enter the rotation value...");
			int n = sc.nextInt();
			for(int i=1;i<=n;i++)
			{
				System.out.println("After "+i+" right rotation of Prime elements...");
				rightRotate(primeElements);
				printElements(primeElements);
			}
		}
		else
			System.out.println("No Prime Elements in given two arrays..");	
	}
}