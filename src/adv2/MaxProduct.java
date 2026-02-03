package adv2;

import java.util.Arrays;

public class MaxProduct 
{
	public static void maxProduct(int [] arr)
	{
		int maxProduct = 0;
		int index1 = 0;
		int index2 = 0;
		
		for(int i= 0;i<=arr.length-1;i++)
		{
			for(int j = i+1;j<=arr.length-1;j++)
			{
				int prod = arr[i] * arr[j];
				if(prod>maxProduct)
				{
					maxProduct = prod;
					index1 = i;
					index2 = j;
				}
			}
		}
		System.out.println("Maximum Product = "+maxProduct);
		System.out.println("Pairs - ("+arr[index1]+", "+arr[index2]+")");
	}
	
	
	public static void main(String[] args) 
	{
		
		int [] a = {2,4,7,5,1,6,3};
//		int [] a = {9,8,7,6,5,4};
		
		System.out.println(Arrays.toString(a));
		
		maxProduct(a);	
	}
}
