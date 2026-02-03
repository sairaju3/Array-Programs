package duplicate_array;

import java.util.Arrays;

public class RemovePrimeDuplicates 
{
	public static boolean checkPrime(int num)
	{
		int count =0;
		for(int i= 1;i<=num;i++)
		{
			if(num%i==0)
				count++;
		}
		return count ==2;
	}
	
	public static int removePrimeDuplicatesAndCount(int[] arr) 
	{
		int visited = Integer.MIN_VALUE;
		int count = 0;
		for (int i = 0; i <= arr.length - 1; i++)
		{
			if (arr[i] != visited && checkPrime(arr[i]))
			{
				for (int j = i + 1; j <= arr.length - 1; j++)
				{
					if (checkPrime(arr[j])) 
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
	
	public static void copyNonPrimeDuplicateElements(int[] arr) 
	{
		int visited = Integer.MIN_VALUE;
		int count = removePrimeDuplicatesAndCount(arr);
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
			System.out.println("No Prime Duplicate Elements.");
	}
	
	public static void main(String[] args)
	{
		int[] a = { 2, 3, 5, 1, 2, 4, 6, 1, 5, 4 ,5,5};
//		int [] a = {2,3,3,4,1,6};
		System.out.println(Arrays.toString(a));

		copyNonPrimeDuplicateElements(a);

	}

}

