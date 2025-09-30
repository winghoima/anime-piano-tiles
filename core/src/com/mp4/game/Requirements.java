package com.mp4.game;

import java.util.ArrayList;

public class Requirements {
	public static void recursiveMethod(int x) {
		if (x == 0) {
			return;
		}
		if (x == 1) {
			return;
		}
		recursiveMethod(--x);
	}
	
	public static String recursiveString(String x, int a) {
		if (a == 1) return x.substring(a-1);
		return x.substring(a-1) + recursiveString(x.substring(0, a), --a);
	}
	
	public static int recursiveArray(int[] x, int y) {
		if (y >= x.length) return 0;
		return x[y] + recursiveArray(x, ++y);
	}
	
	public static int recursiveArrayList(ArrayList<Integer> x, int y) {
		if (y >= x.size()) return 0;
		return x.get(y) + recursiveArrayList(x, ++y);
	}
	
	public static int iterativeBinarySearch(int[] arr, int target) //scrapped right off google classroom (not that i cant do it :))) )
	{
	    int left = 0;
	    int right = arr.length - 1;
	    while (left <= right)
	    {
	      int middle = (left + right) / 2;
	      if (target < arr[middle])
	      {
	        right = middle - 1;
	      }
	      else if (target > arr[middle])
	      {
	        left = middle + 1;
	      }
	      else return middle;
	    }
	    return -1;
	}

	public static void mergeSortArray(int[] arr)
	{
	  int[] temp = new int[arr.length];
	  mergeSortHelperArray(arr, 0, arr.length - 1, temp);
	  for(int i : arr) System.out.print(i + " ");
	  System.out.println();
	}
	
	public static void mergeSortHelperArray(int[] arr, int from, int to, int[] temp)
	{
	  if (from < to)
	  {
	    int middle = (from + to) / 2;
	    mergeSortHelperArray(arr, from, middle, temp);
	    mergeSortHelperArray(arr, middle + 1, to, temp);
	    mergeArray(arr, from, middle, to, temp);
	  }
	}
	
	public static void mergeArray(int[] arr, int from, int mid, int to, int[] temp)
	{
	  int i = from;
	  int j = mid + 1;
	  int k = from;
	  
	  while (i <= mid && j <= to)
	  {
	    if (arr[i] < arr[j])
	    {
	      temp[k] = arr[i];
	      i++;
	    }
	    else
	    {
	      temp[k] = arr[j];
	      j++;
	    }
	    k++;
	  }
	  
	  while (i <= mid)
	  {
	    temp[k] = arr[i];
	    i++;
	    k++;
	  }
	  
	  while (j <= to)
	  {
	    temp[k] = arr[j];
	    j++;
	    k++;
	  }
	  
	  for (k = from; k <= to; k++)
	  {
	    arr[k] = temp[k];
	  }
	}
	
	public static void mergeSortArrayList(ArrayList<Integer> arr)
	{
	  int[] temp = new int[arr.size()];
	  mergeSortHelperArrayList(arr, 0, arr.size() - 1, temp);
	  for(int i : arr) System.out.print(i + " ");
	  System.out.println();
	}
	
	public static void mergeSortHelperArrayList(ArrayList<Integer> arr, int from, int to, int[] temp)
	{
	  if (from < to)
	  {
	    int middle = (from + to) / 2;
	    mergeSortHelperArrayList(arr, from, middle, temp);
	    mergeSortHelperArrayList(arr, middle + 1, to, temp);
	    mergeArrayList(arr, from, middle, to, temp);
	  }
	}
	
	public static void mergeArrayList(ArrayList<Integer> arr, int from, int mid, int to, int[] temp)
	{
	  int i = from;
	  int j = mid + 1;
	  int k = from;
	  
	  while (i <= mid && j <= to)
	  {
	    if (arr.get(i) < arr.get(j))
	    {
	      temp[k] = arr.get(i);
	      i++;
	    }
	    else
	    {
	      temp[k] = arr.get(j);
	      j++;
	    }
	    k++;
	  }
	  
	  while (i <= mid)
	  {
	    temp[k] = arr.get(i);
	    i++;
	    k++;
	  }
	  
	  while (j <= to)
	  {
	    temp[k] = arr.get(j);
	    j++;
	    k++;
	  }
	  
	  for (k = from; k <= to; k++)
	  {
		  arr.set(k, temp[k]);
	  }
	}
}
