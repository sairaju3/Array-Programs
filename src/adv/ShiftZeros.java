package adv;

import java.util.Arrays;

public class ShiftZeros 
{
	
	public static void leftRotate(int [] arr,int index)
	{
			int temp = arr[index];
			for(int i = index;i<=arr.length-2;i++)
			{
				arr[i] = arr[i+1];
			}
			arr[arr.length-1] = temp;
		
		//System.out.println(Arrays.toString(arr));
	}
	
	public static void shiftZeros(int [] arr)
	{
		
//		for(int j =0;j<=arr.length-1;j++)
//		{
//			if(arr[j] == 0)
//			{
//				for(int i = 0;i<=arr.length-1;i++)
//				{
//					int ele = arr[i];
//					if(ele==0)
//					{
//						leftRotate(arr, i);
//					}
//				}	
//			}
//		}
		
		for(int i =arr.length-1;i>=0;i--)
		{
			int ele = arr[i];
			if(ele==0)
				leftRotate(arr, i);
		}
		
	}
		
	public static void main(String[] args) 
	{
//		int [] arr = {1,0,4,5,0,9,0,2};
		
		int [] arr = {0,1,0,0,4,5,0,0,0,0,9,0,2};
		System.out.println("Given Array : "+Arrays.toString(arr));
	
		shiftZeros(arr);
		System.out.println("Zero shifted Array : "+Arrays.toString(arr));		
	}
}
