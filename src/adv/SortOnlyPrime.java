package adv;

import java.util.Arrays;

public class SortOnlyPrime 
{
	public static boolean checkPrime(int num)
	{
		int count = 0;
		for(int i =1;i<=num;i++)
		{
			if(num%i==0)
				count++;
		}
		return count==2;
	}
	
	public static void descendingSort(int []arr)
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(checkPrime(arr[i]))
			{
				for(int j = i+1;j<=arr.length-1;j++)
				{
					if(checkPrime(arr[j]))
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
		}
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {9,5,3,6,2,7,1};
		System.out.println("Given Array : "+Arrays.toString(arr));
		descendingSort(arr);
		System.out.println("Prime Only Sorted Array : "+Arrays.toString(arr));
	}
}
