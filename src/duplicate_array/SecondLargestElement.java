package duplicate_array;

public class SecondLargestElement 
{
	public static void secondLargest(int [] arr)
	{
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		
		/*for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]>largest)
			{
				largest = arr[i];
			}
		}
		
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]!=largest && arr[i]>second)
			{
				second = arr[i];
			}
		}
		System.out.println(second);*/
		
		
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]>largest)
			{
				second = largest;
				largest = arr[i];
			}
			else if(arr[i]>second && arr[i]!=largest)
			{
				second = arr[i];
			}
		}
		System.out.println(second);
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {1,2,3,4,5};
		
		secondLargest(arr);
	}

}
