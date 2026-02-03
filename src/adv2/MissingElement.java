package adv2;

public class MissingElement 
{
	public static int missingElement(int [] arr)
	{
		int arrSum = 0;
		int totalSum = 0;
		
		int n = arr.length + 1;    // one element is missing
		
		for(int i=0;i<=arr.length-1;i++)
		{
			arrSum = arrSum + arr[i];
		}
		
		totalSum = n*(n+1)/2;       // formula - sum of first n numbers
		
		return totalSum - arrSum;
	}
	
	public static void main(String[] args) 
	{
		int arr [] = {1,2,3,5};
//		int arr [] = {};
		
		int n = missingElement(arr);
		System.out.println(n);
	}

}
