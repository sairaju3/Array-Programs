package adv2;

import java.util.Arrays;

public class PrefixSum 
{
	public static int[] prefixSum(int [] arr)
	{	
		int [] prefixSum = new int [arr.length];
		for(int i= 0;i<=arr.length-1;i++)
		{
			int sum = 0;
			for(int j = i;j>=0;j--)
			{
				sum = sum + arr[j];
			}
			prefixSum[i] =sum;
		}
//		System.out.println(Arrays.toString(prefixSum));
		return prefixSum;
	}
	
	
	public static void main(String[] args) 
	{
		int [] a = {2,4,7,5,1,6};
//		int [] a = {9,8,7,6,5,4};
		
		System.out.println(Arrays.toString(a));
		
		int [] prefixSumArray = prefixSum(a);
		System.out.println(Arrays.toString(prefixSumArray));
	}
}
