package duplicate_array;

import java.util.Arrays;

public class FrequencyOfPrimeElement
{
	public static boolean checkPrime(int num)
	{
		int count = 0;
		for(int i = 1;i<=num;i++) 
		{
			if(num%i==0)
				count++;
		}
		return count==2;
	}
	
	public static void frequencyPrimeElement(int [] arr)
	{
		int visited = Integer.MIN_VALUE;
		
		System.err.println("Prime Elements & Frequency");
		for(int i = 0;i<= arr.length-1;i++)
		{
			if(arr[i]!=visited && checkPrime(arr[i]))
			{
				int count = 1;
				for(int j= i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j])
					{
						count++;
						arr[j]=visited;
					}
				}
				System.out.println("Element "+arr[i]+" -> Frequency :"+count);
			}
		}
	}
	
	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5,1,2,3,4,5,6,5,5,7};
		System.out.println(Arrays.toString(arr));
		frequencyPrimeElement(arr);
	}

}
