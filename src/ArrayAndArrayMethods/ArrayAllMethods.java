package ArrayAndArrayMethods;

import java.util.Arrays;

public class ArrayAllMethods {

	public static void main(String[] args) {
		 
		// 1. Declaration and Initialization
        // Purpose: Creates an array and stores multiple values.
        // Syntax: dataType[] arrayName = {values};
        // Return Type: Array (int[])
		
		int[] arr = {50, 20, 40, 10, 30};
		
		System.out.println("Original Array: " + Arrays.toString(arr));
		
		// 2. length
        // Purpose: Returns the total number of elements in an array.
        // Syntax: array.length
        // Return Type: int
		
		int size = arr.length;
		
		System.out.println("length: " + size);
		System.out.println("Datatype: " + ((Object) size).getClass().getSimpleName());
		
		// 3. Accessing Array Elements
        // Purpose: Accesses an element using its index.
        // Syntax: array[index]
        // Return Type: int (for int array)
		
		int element = arr[0];
		
		System.out.println("Element at index 0: " + element);
		
		 // 4. Updating Array Elements
        // Purpose: Updates an existing element at a particular index.
        // Syntax: array[index] = value;
        // Return Type: void (assignment statement)
		
		arr[0] = 100;
		
		System.out.println("After Updating: " + Arrays.toString(arr));
		
		 // 5. toString()
        // Purpose: Converts array elements into a readable String format.
        // Syntax: Arrays.toString(array)
        // Return Type: String
		
		String str = Arrays.toString(arr);
		
		System.out.println("toString(): " + str);
		System.out.println("Datatype: " + ((Object) str).getClass().getSimpleName());
		
		// 6. sort()
        // Purpose: Sorts array elements in ascending order.
        // Syntax: Arrays.sort(array)
        // Return Type: void
		
		int[] a1 = {50, 20, 40, 10, 30};
		
		Arrays.sort(a1);
		
		System.out.println("Sort(): " + Arrays.toString(a1));
		
		// 7. binarySearch()
        // Purpose: Searches for an element in a sorted array.
        // Syntax: Arrays.binarySearch(array, key)
        // Return Type: int (returns index if found, otherwise negative value)
		
		int search = Arrays.binarySearch(a1, 30);
		
		System.out.println("binarySearch(): " + search);
		System.out.println("Datatype: " + ((Object) search).getClass().getSimpleName());
		
		// 8. equals()
        // Purpose: Checks whether two arrays contain the same elements
        // in the same order.
        // Syntax: Arrays.equals(array1, array2)
        // Return Type: boolean
		
		int[] a2 = {10, 20, 30};
		int[] a3 = {10, 20, 30};
		
		boolean result = Arrays.equals(a2, a3);
		
		System.out.println("equals(): " + result);
		System.out.println("Datatype: " + ((Object) result).getClass().getSimpleName());
		
		 // 9. fill()
        // Purpose: Fills all or a specified range of array elements
        // with the given value.
        // Syntax: Arrays.fill(array, value)
        // Return Type: void
		
		int[] a4 = new int[5];
		
		Arrays.fill(a4, 100);
		
		System.out.println("fill(): " + Arrays.toString(a4));
		
		// 10. copyOf()
        // Purpose: Creates a copy of an array with a specified length.
        // Syntax: Arrays.copyOf(array, newLength)
        // Return Type: Same array type (int[])
		
		int[] a5 = Arrays.copyOf(a2, 5);
		
		System.out.println("copyOf(): " + Arrays.toString(a5));
		
		// 11. copyOfRange()
        // Purpose: Copies elements from a specified range.
        // Syntax: Arrays.copyOfRange(array, from, to)
        // Return Type: Same array type (int[])
        // Note: Ending index is exclusive.
		
		int[] a6 = Arrays.copyOfRange(a2, 0, 2);
		
		System.out.println("copyOfRange(): " + Arrays.toString(a6));
		
		// 12. compare()
        // Purpose: Compares two arrays lexicographically.
        // Returns 0 if equal, negative if first is smaller,
        // positive if first is greater.
        // Syntax: Arrays.compare(array1, array2)
        // Return Type: int
		
		int[] a7 = {10, 20, 30};
		int[] a8 = {10, 20, 30};
		
		int compare = Arrays.compare(a7, a8);
		
		System.out.println("compare(): " + compare);
		
		// 13. mismatch()
        // Purpose: Finds the first index where two arrays differ.
        // Returns -1 if both arrays are equal.
        // Syntax: Arrays.mismatch(array1, array2)
        // Return Type: int
		
		int mismatch = Arrays.mismatch(a7,  a8);
		
		System.out.println("mismatch(): " + mismatch);
		
		// 14. hashCode()
        // Purpose: Returns the hash code of an array.
        // Syntax: Arrays.hashCode(array)
        // Return Type: int
		
		int hash = Arrays.hashCode(a2);
		
		System.out.println("hashcode(): " + hash);
		
		// 15. deepEquals()
        // Purpose: Compares nested or multidimensional arrays.
        // Syntax: Arrays.deepEquals(array1, array2)
        // Return Type: boolean
		
		int[][] d1 = {{1, 2}, {3, 4}};
		int[][] d2 = {{1, 2}, {3, 4}};
		
		boolean deepResult = Arrays.deepEquals(d1, d2);
		
		System.out.println("deepEquals(): " + deepResult);
		
		// 16. deepToString()
        // Purpose: Converts multidimensional array elements
        // into a readable String format.
        // Syntax: Arrays.deepToString(array)
        // Return Type: String
		
		String deepstr = Arrays.deepToString(d1);
		
		System.out.println("deepToString(): " + deepstr);
		
		// 17. deepHashCode()
        // Purpose: Returns the hash code of a nested array.
        // Syntax: Arrays.deepHashCode(array)
        // Return Type: int
		
		int deepHash = Arrays.deepHashCode(d1);
		
		System.out.println("deepHashCode(): " + deepHash);
		
		// 18. stream()
        // Purpose: Converts an array into a stream for processing.
        // Syntax: Arrays.stream(array)
        // Return Type: IntStream (for int array)
		
		int sum = Arrays.stream(a2).sum();
		
		System.out.println("Stream().sum(): " + sum);
		System.out.println("Datatype: " + ((Object) sum).getClass().getSimpleName());
		
		// 19. parallelSort()
        // Purpose: Sorts array elements using parallel sorting.
        // Syntax: Arrays.parallelSort(array)
        // Return Type: void
		
		int[] a9 = {90, 40, 70, 10, 50};
		
		Arrays.parallelSort(a9);
		
		System.out.println("parallelSort(): " + Arrays.toString(a9));
		
		// 20. setAll()
        // Purpose: Assigns values to every array index
        // using a generator function.
        // Syntax: Arrays.setAll(array, generator)
        // Return Type: void
		
		int[] a10 = new int[5];
		
		Arrays.setAll(a10, i -> i * 10);
		
		System.out.println("setAll(): " + Arrays.toString(a10));
		
		// 21. toString() - Character Array
        // Purpose: Converts character array elements into String format.
        // Syntax: Arrays.toString(charArray)
        // Return Type: String
		
		char[] ch = {'J', 'A', 'V', 'A'};
		
		String charStr = Arrays.toString(ch);
		
		System.out.println("Character Array: " + charStr);
		
		// 22. clone()
        // Purpose: Creates a shallow copy of the original array.
        // Syntax: array.clone()
        // Return Type: Same array type (int[])
		
		int[] original = {10, 20, 30};
		
		int[] cloned = original.clone();
		
		System.out.println("clone(): " + Arrays.toString(cloned));
		
		// 23. For Loop
        // Purpose: Iterates through array elements using index.
        // Syntax: for (int i = 0; i < array.length; i++)
        // Return Type: void (loop statement)
		
		System.out.print("For Loop: ");
		
		for (int i = 0; i < a2.length; i++) {
			System.out.print(a2[i] + " ");
		}
		System.out.println();
		
		// 24. Enhanced For Loop
        // Purpose: Iterates through array elements without using index.
        // Syntax: for (dataType variable : array)
        // Return Type: void (loop statement)
		
		System.out.print("Enhanced For Loop: ");
		
		for (int value : a2) {
			System.out.print(value + " ");
		}
		System.out.println();
	}
}
