package adv2;

import java.util.Arrays;

public class LeaderElements 
{
	public static void findLeaderElements(int [] arr)
	{
		for(int i= 0;i<=arr.length-1;i++)
		{
			boolean cond = true;
			// int temp = arr[i];
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]<arr[j])
				{
					cond = false;
					break;
					//arr[i] = arr[j];
				}
			}
//			if(arr[i]==temp)
			if(cond)
				System.out.println(arr[i]);
		}
	}
	public static void main(String[] args) 
	{
		int [] a = {8,4,7,5,1,6,3,2};
//		int [] a = {9,8,7,6,5,4};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println("Leader Elements....");
		findLeaderElements(a);
		
	}
}
