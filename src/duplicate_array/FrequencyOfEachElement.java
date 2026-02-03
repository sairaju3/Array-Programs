package duplicate_array;


public class FrequencyOfEachElement 
{
	public static void frequencyOfEachElement(int [] arr)
	{
		int  visited = Integer.MIN_VALUE;
		for(int i = 0;i<=arr.length-1;i++)
		{
			if(arr[i]!= visited)
			{
				int count = 1;  // every element present in the array atleast present one time
				
				for(int j = i+1;j<=arr.length-1;j++)
				{
					if (arr[i]==arr[j])
					{
						count++;
						arr[j] = visited;
					}
				}
				
				System.out.println("Element "+arr[i]+" -> Frequency : "+count);
			}
		}
	}
	
	public static void main(String[] args) 
	{
		int [] arr = {2,5,2,9,5,2};
		frequencyOfEachElement(arr);	
	}
}
