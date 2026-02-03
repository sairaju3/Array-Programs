package rotationArrayElements;

import java.util.Scanner;

public class EvenElementsLeftRotateNtimes 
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
	
	public static int countEvenElements(int[] arr)
	{
		int count = 0;
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	
	public static int[] copyEvenElements(int[] a,int totalCount)
	{
		int [] b = new int[totalCount];
		int index=0;
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
				b[index++] = a[i];
		}
		return b;
	}
	
	public static void leftRotate(int [] arr)
	{
		int temp = arr[0];
		for(int i = 0;i<=arr.length-2;i++)
		{
			arr[i]= arr[i+1];
		}
		arr[arr.length-1]= temp;
	}
	
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int [] arr = {1,2,3,4,5,6,7,8};
//		int [] arr = {1,3,5,7};
		
		System.out.println("Given Array...");
		printElements(arr);
		
		int totalSize = countEvenElements(arr);
		if(totalSize>0)
		{
			int [] evenElements = copyEvenElements(arr, totalSize);
			System.out.println("Even Elements in array");
			printElements(evenElements);
			
			System.out.println("Enter rotation value...");
			int n = sc .nextInt();
			
			for(int i = 1;i<=n;i++)
			{
				System.out.println("After "+i+" left rotation of even elements");
				leftRotate(evenElements);
				printElements(evenElements);
			}
		}
		else
			System.out.println("No Even Elements in Array..");
	}
}
