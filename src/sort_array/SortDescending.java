package sort_array;

public class SortDescending
{
	public static void printElements(int[] arr)
	{
		System.out.print("[");
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if (i == arr.length - 1)
				System.out.print(arr[i]);
			else
				System.out.print(arr[i] + ",");
		}
		System.out.println("]");
	}

	public static void descendingSort(int[] a)
	{
		//current index - for loop
		for (int i = 0; i <= a.length - 1; i++) 
		{
			// for loop - next index
			for (int j = i + 1; j <= a.length - 1; j++) 
			{
				if (a[i] < a[j]) 
				{
					// Swapping using third variable
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
	}

	public static void main(String[] args)
	{
		int[] a = { 6, 5, 1, 4 };
		System.out.println("Before Sorting");
		printElements(a);

		descendingSort(a);

		System.out.println("After Sorting");
		printElements(a);
	}
}
