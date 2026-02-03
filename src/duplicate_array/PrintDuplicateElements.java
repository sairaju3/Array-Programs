package duplicate_array;

import java.util.Arrays;

public class PrintDuplicateElements 
{
	public static void duplicateElements(int [] arr)
	{
		int visited = Integer.MIN_VALUE;
		boolean condition = true;
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				int count = 1;
				for(int j=i+1;j<=arr.length-1;j++)
				{
					if(arr[i] == arr[j])
					{
						count++;
						arr[j] = visited;
					}
				}
				if(count>1)
				{
					System.out.println(arr[i]);					
					condition = false;
				}
			}
		}
		if(condition)
			System.out.println("No Duplicate Elements");
	}
	
	public static void main(String[] args) 
	{
//		int [] arr = {2,5,2,9,5,2};
		int [] arr = {1,2,3,4,5};
		System.out.println(Arrays.toString(arr));
		duplicateElements(arr);
		
	}
}
