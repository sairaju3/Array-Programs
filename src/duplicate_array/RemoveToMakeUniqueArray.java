package duplicate_array;

import java.util.Arrays;

public class RemoveToMakeUniqueArray 
{
	public static void frequencyElements(int [] arr)
	{
		int visited = Integer.MIN_VALUE;
		boolean found = false;
		int rep = 0;
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=visited)
			{
				int count = 1;
				
				for(int j=i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j])
					{
						count ++;
						arr[j] =visited;
					}
				}
				if(count>1)
				{
					rep++;
					found = true;
				}
			}
		}
		if(rep>0)
			System.out.println("no of elements to remove make array unique :"+rep);
		if(!found)
			System.out.println("No Non-Repeated Element");
	}
	
	public static void main(String[] args) 
	{
//		int [] arr= {1, 2, 3,3, 2, 1, 4,4};
//		int [] arr= {1, 2, 3, 2, 1, 4,4,7};
//		int [] arr= {1, 2, 3, 2, 1, 4,4};
		int [] arr= {1, 2, 3, 4,5};
		
		
		System.out.println(Arrays.toString(arr));
		
		frequencyElements(arr);
		
	}
}
