package adv;

import java.util.Arrays;

public class SortOnlyEven 
{
	public static void ascendingSort(int []arr)
	{
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
			{
				for(int j = i+1;j<=arr.length-1;j++)
				{
					if(arr[j]%2==0)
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
		}
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {8,5,3,6,2,7,4};
		System.out.println("Given Array : "+Arrays.toString(arr));
		ascendingSort(arr);
		System.out.println("Even only sorted Array : "+Arrays.toString(arr));
			
	}

}
