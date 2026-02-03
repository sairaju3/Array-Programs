package sort_array;

public class EvenElementsSort 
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
	
	public static int countEvenElements(int arr[])
	{
		int count = 0;
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
				count++;
		}
		return count;
	}
	
	public static int[] copyEvenElements(int a[],int totalCount)
	{
		int [] b = new int [totalCount];
		int index =0;
		for(int i = 0;i<=a.length-1;i++)
		{
			if(a[i]%2==0)
			{
				b[index++] = a[i]; 
			}
		}
		return b;
	}
	
	public static void ascendingSort(int arr[])
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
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
//		int a [] = {8,2,1,5,3,4,7,6};
		int a [] = {1,2,3,4,1,4,5};
		System.out.println("Given Array");
		printElements(a);

		int totalSize = countEvenElements(a);
		if(totalSize>0)
		{
			int [] evenElements = copyEvenElements(a, totalSize);
			System.out.println("Even elements in the given array");
			printElements(evenElements);
			
			System.out.println("Ascending Sort Even Elements");
			ascendingSort(evenElements);
			printElements(evenElements);
		}
		else
			System.out.println("No even elements in the array");
	}
}
