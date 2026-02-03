package duplicate_array;

public class Vparcatise2
{
	public static int evenSum(int [] arr)
	{
		int sum =0;
		int count =0;
		
		for(int i=arr.length-1;i>=0;i--)
		{
			if(arr[i]%2==0)
			{
				sum = sum+arr[i];
				count++;
			}
			if(count==4)
			{
				System.out.println("Sum "+sum);
				break;
			}
		}
		return sum;
	}
	public static void main(String[] args) 
	{
		int [] arr = {1,2,3,5,4,6,7,2,4,9,3,7,6};//6426=18
		
		
		int sum = evenSum(arr);
		System.out.println(sum);
		
	}

}
