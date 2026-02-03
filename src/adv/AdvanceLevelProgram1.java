package adv;

import java.util.Arrays;
import java.util.Scanner;

public class AdvanceLevelProgram1 
{
	static Scanner sc = new Scanner(System.in);
	
	public static int[] elementsInput(int size)
	{
		int [] arr = new int [size];
		System.out.println("Enter the elements one -by -one");
		for(int i =0;i<=arr.length-1;i++)
		{
			System.out.println("Enter the element for the index "+i);
			arr[i] = sc.nextInt();
			
		}
		return arr;
	}
	
	public static void ascendingOrder(int [] arr)
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if (arr[i]>arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	public static void descendingOrder(int [] arr)
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if (arr[i]<arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	public static int[] merge(int [] sb1,int[] sb2)
	{
		int [] mergedArray = new int[sb1.length+sb2.length];
		for(int i = 0;i<=sb1.length-1;i++)
		{
			mergedArray[i] = sb1[i];
		}
		
		int index = sb1.length;
		for(int i =0;i<=sb2.length-1;i++)
		{
			mergedArray[index++] = sb2[i];
		}
		return mergedArray;
	}
	
	public static int[] splitSortAndMerge(int [] arr)
	{
		int firstArraySize = 0;
		int secondArraySize = 0;
		
		if(arr.length%2==0)
		{
			firstArraySize= arr.length/2;
			secondArraySize = firstArraySize;
		}
		else
		{
			firstArraySize= arr.length/2+1;
			secondArraySize = arr.length-firstArraySize;
		}
		
		int [] subArray1 = new int[firstArraySize];
		int [] subArray2 = new int[secondArraySize];
		
		for(int i =0 ;i<=subArray1.length-1;i++)
		{
			subArray1[i] = arr[i];
		}
		
		int index = subArray1.length;
		for(int i =0 ;i<=subArray2.length-1;i++)
		{
			subArray2[i] = arr[index++];
		}
		
		System.out.println("First Sub Array : "+Arrays.toString(subArray1));
		System.out.println("Second Sub Array : "+Arrays.toString(subArray2));
		
		descendingOrder(subArray1);
		ascendingOrder(subArray2);
		System.out.println("Sorted Sub Array-1 : "+Arrays.toString(subArray1));
		System.out.println("Sorted Sub Array-2 : "+Arrays.toString(subArray2));
		
		int [] result = merge(subArray1, subArray2);
		System.out.println("Merged Array : "+Arrays.toString(result));
		return result;
			
	}
	
	public static void leftRotation(int []arr,int n)
	{
		for(int r = 1;r<=n;r++)
		{
			int temp = arr[0];
			for(int i = 0;i<=arr.length-2;i++)
			{
				arr[i] = arr[i+1];
				
			}
			arr[arr.length-1]= temp;			
		}
	}
	public static void rightRotation(int []arr,int n)
	{
		for(int r = 1;r<=n;r++)
		{
			int temp = arr[arr.length-1];
			for(int i = arr.length-1;i>=1;i--)
			{
				arr[i] = arr[i-1];
				
			}
			arr[0]= temp;		
		}
	}
	
	public static void main(String[] args) 
	{
		System.out.println("enter the size of the array");
		int size = sc.nextInt();
		int [] arr = elementsInput(size);
		System.out.println("Given Array : "+Arrays.toString(arr));
		
		int [] mergedArray = splitSortAndMerge(arr);
		
		System.out.println("Do you want to perform Rotations ? Y/N");
		char ch = sc.next().charAt(0);
		
		if(ch=='Y' || ch == 'y')
		{
			System.out.println("Choose the type of rotation....");
			System.out.println("1. LEFT Rotation");
			System.out.println("2. RIGHT Rotation");
			int choice = sc.nextInt();
			
			System.out.println("Enter how many rotations ?");
			int n = sc.nextInt();
			if(choice==1)
			{				
				leftRotation(mergedArray,n);
				System.out.println("After Left rotating "+n+" times ...");
				System.out.println(Arrays.toString(mergedArray));
			}
			else if(choice==2)
			{
				rightRotation(mergedArray,n);
				System.out.println("After Right rotating "+n+" times ...");
				System.out.println(Arrays.toString(mergedArray));	
			}
			else
			{
				System.out.println("invalid choice...");
			}
		}
		else
			System.out.println("Thank You...! Program End");	
	}
}
