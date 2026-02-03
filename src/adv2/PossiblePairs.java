package adv2;

import java.util.Arrays;

public class PossiblePairs 
{
	public static void possiblePairs(int [] arr)
	{
		int sum = 7;
		boolean pairFound = true;
		for(int i= 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				if(arr[i]+arr[j]==sum)
				{
					System.out.println("("+arr[i]+", "+arr[j]+")");
					pairFound=false;
				}
			}
		}
		if(pairFound)
			System.out.println("No Pairs");
	}
	public static void main(String[] args) 
	{
//		int [] a = {2,4,7,5,1,6,3};
		int [] a = {9,8,7,6,5,4};
		
		System.out.println(Arrays.toString(a));
		
		System.out.println("Possible Pairs for sum is 7");
		possiblePairs(a);
	}
}
