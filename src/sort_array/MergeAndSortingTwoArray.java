package sort_array;

public class MergeAndSortingTwoArray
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
	
	public static void ascendingSort(int [] arr)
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
	
	public static void descendingSort(int arr[])
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]<arr[j])
				{
					int temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	
	public static int[] mergeArray(int []a ,int []b)
	{
		int [] c = new int[a.length+b.length];
		int index=0;
		
		for(int i =0;i<=a.length-1;i++)
		{
			c[index++] = a[i];
		}
		for(int i =0;i<=b.length-1;i++)
		{
			c[index++] = b[i];
		}
		
		return c;
	}
	
	public static void main(String[] args)
	{
		int [] a = {5,4,3,2,1};
		int [] b = {6,7,8,9,10};
		
		System.out.println("First Array");
		printElements(a);
		System.out.println("Second Array");
		printElements(b);
		
		System.out.println("Ascending Sort First Array");
		ascendingSort(a);
		printElements(a);
		System.out.println("Descending Sort Second Array");
		descendingSort(b);
		printElements(b);
		
		int [] mergeElements = mergeArray(a, b);
		System.out.println("Merged Two Sorted Arrays");
		printElements(mergeElements);
	}

}
