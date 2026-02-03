package rotationArrayElements;

import java.util.Scanner;

public class LeftRotationOfArrayElementsNtimes 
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
	
	public static void leftRotateElements(int [] a)
	{
		int temp = a[0];
		for(int i = 0 ;i<=a.length-2;i++)
		{
			a[i] = a[i+1];
		}
		a[a.length-1]=temp;
	}
	
	public static void ntimesRotate(int n, int [] arr)
	{
		for(int i =1;i<=n;i++)
		{
			System.out.println("After "+i+" rotation");
			leftRotateElements(arr);
			printElements(arr);
			System.out.println("________________");
		}
	}
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the rotation times");
		int n = sc.nextInt();
		
		int a [] = {1,2,3,4,5};
		
		System.out.println("Before Rotation");
		printElements(a);
		
		ntimesRotate(n, a);
		
//		for(int i =1;i<=n;i++)
//		{
//			System.out.println("After "+i+" Left Rotation ");
//			
//			leftRotateElements(a);
//			printElements(a);					
//		}	
	}
}
