package duplicate_array;

import java.util.Arrays;

public class FrequencyOfEachEvenElement
{
	public static void frequencyEvenElement(int [] arr)
	{
		int visited = Integer.MIN_VALUE;
		
		System.err.println("Even Elements & Frequency");

		for(int i = 0;i<= arr.length-1;i++)
		{
			if(arr[i]!=visited && arr[i]%2==0)
			{
				int count = 1;
				for(int j= i+1;j<=arr.length-1;j++)
				{
					if(arr[i]==arr[j] && arr[j]%2==0)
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
		int [] arr = {1,2,3,4,5,1,2,3,4,5,6};
		System.out.println(Arrays.toString(arr));
		frequencyEvenElement(arr);
	}

}
