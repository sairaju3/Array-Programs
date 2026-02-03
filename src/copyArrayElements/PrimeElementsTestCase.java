package copyArrayElements;

public class PrimeElementsTestCase
{
	public static void printElements(int[] arr) 
	{
		System.out.print("[");
		for (int i = 0; i <= arr.length - 1; i++)
		{
			System.out.print(arr[i] + " ");
		}
		System.out.println("]");
	}
  
	public static boolean checkPrime(int num) 
	{
		int count = 0;
		for (int i = 1; i <= num; i++) 
		{
			if (num % i == 0)
				count++;
		}
		return count == 2;
	}

	public static int countOfPrimeNumbers(int[] arr) 
	{
		int count = 0;
		for (int i = 0; i <= arr.length - 1; i++) 
		{
			if (checkPrime(arr[i]))
				count++;
		}
		return count;
	}

	public static int[] primeElementsArray(int[] arr, int[] newArray) 
	{
		int index = 0;
		for (int i = 0; i <= arr.length - 1; i++) 
		{
			if (checkPrime(arr[i]))
				newArray[index++] = arr[i];
		}
		return newArray;
	}

	public static void main(String[] args) 
	{
//		int [] arr = {1,2,3,4,5,6,7};
		int[] arr = { 4, 8, 12, 6 };
		System.out.println("Elements in the given array");
		printElements(arr);

		int count = countOfPrimeNumbers(arr);
		if (count == 0)
			System.out.println("No Prime Elements in the given Array...");
		else
		{
			int[] newArray = new int[count];
			primeElementsArray(arr, newArray);

			System.out.println("Prime Numbers in given array....");
			printElements(newArray);
		}
	}
}
