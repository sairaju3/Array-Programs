package adv;

import java.util.Arrays;

public class ShiftEvenElements 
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
	
	public static void shiftEven(int [] arr)
	{
		/*for(int j =0;j<=arr.length-1;j++)
		{
			if(arr[j]%2== 0)
			{
				for(int i = 0;i<=arr.length-1;i++)
				{
					int ele = arr[i];
					if(ele%2==0)
					{
						leftRotate(arr, i);     // follow another logic to shift
					}
				}	
			}
		} */
		
		for(int i = arr.length-1;i>=0;i--)
		{
			int ele = arr[i];
			if(ele%2==0)
			{
				leftRotate(arr, i);
			}
		}
	}
		
	public static void main(String[] args) 
	{
//		int [] arr = {1,0,4,5,0,9,0,2};
		
		int [] arr = {1,2,4,1,3,4,5,6,7,8,9};
		System.out.println("Given Array : "+Arrays.toString(arr));
	
		shiftEven(arr);
		System.out.println("Even shifted Array : "+Arrays.toString(arr));		
	}
}
