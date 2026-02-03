package adv2;

import java.util.Arrays;

public class RearrangeHighAndLow 
{
	public static void ascending(int [] arr)
	{
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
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
	
	public static void rearrange(int[] arr)
	{
		ascending(arr);
		
		int low = 0;
		int high = arr.length-1;
		int [] res = new int [arr.length];
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(i%2==0)
			{
				res[i] = arr[low++];
			}
			else
			{
				res[i] = arr[high--];
			}
		}
		
		System.out.println(Arrays.toString(res));
	}
	
	public static void main(String[] args) 
	{
//		int [] arr = {1,2,3,4,5,6};
		int [] arr = {11,4,6,9,3,1};
		
		rearrange(arr);
	}

}
