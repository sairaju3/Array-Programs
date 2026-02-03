package adv2;

import java.util.Arrays;

public class ReplaceElementGreatest 
{
	public static int[] greatestReplace(int [] arr)
	{
		for(int i= 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]<arr[j])
				{
					arr[i] = arr[j];
				}
			}
		}
		arr[arr.length-1]=-1;
		return arr;
	}
	public static void main(String[] args) 
	{
//		int [] a = {2,4,7,5,1,6,3};
		int [] a = {9,8,7,6,5,4};
		System.out.println(Arrays.toString(a));
		
		System.out.println(Arrays.toString(greatestReplace(a)));
		
	}
}
