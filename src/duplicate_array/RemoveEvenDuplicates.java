package duplicate_array;

import java.util.Arrays;

public class RemoveEvenDuplicates
{
	public static int removeEvenDuplicates(int[] arr) 
	{
		int visited = Integer.MIN_VALUE;
		int count = 0;
		
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if (arr[i] != visited && arr[i] % 2 == 0)
			{
				for (int j = i + 1; j <= arr.length - 1; j++)
				{
					if (arr[j] % 2 == 0) 
					{
						if (arr[i] == arr[j])
						{
							arr[j] = visited;
							count++;
						}
					}
				}
			}
		}
		return count;
	}

	public static void copyNonEvenDuplicateElements(int[] arr) 
	{
		int visited = Integer.MIN_VALUE;
		int count = removeEvenDuplicates(arr);
		if (count > 0) 
		{
			int[] newArray = new int[arr.length - count];
			int index = 0;

			for (int i = 0; i <= arr.length - 1; i++)
			{
				if (arr[i] != visited) 
				{
					newArray[index++] = arr[i];
				}
			}
			System.out.println(Arrays.toString(newArray));

		} 
		else
			System.out.println("No Even Duplicate Elements.");
	}

	public static void main(String[] args)
	{
		int[] a = { 2, 3, 5, 1, 2, 4, 6, 1, 5, 4 };
//		int [] a = {2,3,3,4,1,6};
		System.out.println(Arrays.toString(a));

		copyNonEvenDuplicateElements(a);

	}
} 