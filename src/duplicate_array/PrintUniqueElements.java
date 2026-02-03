package duplicate_array;

import java.util.Arrays;

public class PrintUniqueElements
{
	public static void uniqueElements(int[] arr)
	{
		boolean condition = true;
		int visited = Integer.MIN_VALUE;
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				int count = 1;
				for(int j = i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j])
					{
						count++;
						arr[j]=visited;
					}
				}
				if(count==1)
				{
					System.out.println(arr[i]);
					condition= false;					
				}
			}
		}
		
		if(condition)
			System.out.println("No Unique Elements");
	}
	public static void main(String[] args) 
	{
//		int [] arr = {1,2,4,1,5,2};
//		int [] arr = {1,2,1,2,3,2,3};
		int [] arr = {1,1,4,4,5,5};
		System.out.println(Arrays.toString(arr));
		uniqueElements(arr);
	}
}
