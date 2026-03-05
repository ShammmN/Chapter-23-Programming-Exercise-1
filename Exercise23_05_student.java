/*
 * Name: Chapter 23 Programming Exercise 1
 * Purpose: Rewrite the mergeSort method to recursively sort the first half of the array and the second half of the array without 
 * creating new temporary arrays, then merge the two into a temporary array and copy its contents to the original array.
 * Programmer: Sham Nemer
 * Date: 03 / 05 / 2026
 */

public class Exercise23_05_student {
  /** The method for sorting the numbers */
  public static void mergeSort(int[] list) {
    // Calling the recursive mergeSort method with the appropriate parameters
      mergeSort(list, 0, list.length - 1);


  }
  // A recursive method for merge sort
  private static void mergeSort(int[] list, int low, int high) {
    // Base case: If the low index is less than the high index, we need to sort
    if (low < high) {
      int mid = (low + high) / 2;
      // Recursively sort the first half and the second half of the array
      mergeSort(list, low, mid);
      mergeSort(list, mid + 1, high);
      // Merge the two halves into a temporary array and copy its contents to the original array
      int[] temp = merge(list, low, high);
      System.arraycopy(temp, 0, list, low, temp.length);


    }
  }
  // A method to merge two sorted subarrays into a temporary array
  private static int[] merge(int[] list, int low, int high) {
    int[] temp = new int[high - low + 1];
 
    int mid = (low + high) / 2;
    int current1 = low; // Current index in list1
    int current2 = mid + 1; // Current index in list2
    int current3 = 0; // Current index in temp

    while (current1 <= mid && current2 <= high) {
      if (list[current1] < list[current2])
        temp[current3++] = list[current1++];
      else
        temp[current3++] = list[current2++];
    }

    while (current1 <= mid)
      temp[current3++] = list[current1++];

    while (current2 <= high)
      temp[current3++] = list[current2++];
    
    return temp;
  }



  /** A test method */
  public static void main(String[] args) {
    int[] list = {2, 3, 2, 5, 6, 1, -2, 3, 14, 12, -5};
    mergeSort(list);
    for (int i = 0; i < list.length; i++)
      System.out.print(list[i] + " ");
  }
}
