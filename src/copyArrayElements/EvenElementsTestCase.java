package copyArrayElements;

public class EvenElementsTestCase 
{
	
	public static void printElements(int[] arr)
	{
		System.out.print("[");
		for(int i =0;i<=arr.length-1;i++)
		{
			System.out.print(arr[i] +" ");
		}
		System.out.println("]");
	}
	
	public static int countEvenElements(int [] arr)
	{
		int count= 0;
		for(int i =0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
			count++;
		}
		return count;
	}
	
	public static int[] copyElements(int[]arr, int[]newArray)  
	{
		int index =0;
		for(int i =0;i<=arr.length-1;i++)
		{
			int ele = arr[i];
			if(ele%2==0)
			{
				newArray[index++] = ele;
			}
		}
		return newArray;
	}
	
	public static void main(String[] args) 
	{
//		int [] arr = {1,2,3,4,5,6};
		int [] arr = {1,3,5};
		printElements(arr);
		int count = countEvenElements(arr);
		if(count == 0)
			System.out.println("No Even elements present in the given array");
		else
		{
			int [] newArray = new int[count];
			copyElements(arr, newArray);
			System.out.println("After copying...");
			printElements(newArray);
		}	
	}
}
