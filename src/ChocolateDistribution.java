/**
 * ChocolateDistribution.java
 *
 * Your Name:        Buse Melek Yorulmaz
 * Your Student ID:  250444030
 * Your Date:        7/12/2026
 */
import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    //implementing Merge Sort.
    public static void mergeSort(int[] arr, int left, int right) {

        //Step 1:checking whether the subarray has more than one element.
        if (left < right){

            //Step 2:finding the middle index.
            int mid = (right + left) / 2;

            //Step 3:recursively sorting the left half.
            mergeSort(arr, left, mid);

            //Step 4:recursively sorting the right half.
            mergeSort(arr, mid + 1, right);

            //Step 5:merging the two sorted halves.
            merge(arr, left, mid, right);
        }
    }

    //merging two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {

        //Step 1:creating temporary arrays for the left and right halves.
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        //Step 2:copying the elements into the temporary arrays.
        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        //Step 3:initializing index variables for both arrays and the original array.
        int i = 0, j = 0;
        int k = left;

        //Step 4:comparing elements and copy the smaller one into the original array.
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        //Step 5:copying any remaining elements.
        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }
}

//finding the minimum difference.

public static int[] findMinDifference(int[] arr, int m) {

    int n = arr.length;

    //Step 1:checking whether the number of students is valid.
    //if m <= 0 or m > n, returning null.
    if (m <= 0 || m > n) {
        return null;
    }

    //Step 2:sorting the array using the mergeSort() method.
    ChocolateDistribution.mergeSort(arr, 0, n - 1);

    //Step 3:initializing the minimum difference.
    //using Integer.MAX_VALUE.
    int minDifference = Integer.MAX_VALUE;

    //Step 4:creating a variable to store the starting index
    //of the group that has the minimum difference.
    //initializing it to 0.
    int startIndex = 0;

    //Step 5:examining every consecutive group of m packets.
    //using a for loop from i = 0 to i <= n - m.
    for (int i = 0; i <= n - m; i++) {

        //Step 6:calculating the difference between the
        //last and first elements of the current group.
        int diff = arr[i + m - 1] - arr[i];

        //Step 7:if the calculated difference is smaller
        //than the current minimum difference:
        //first updating minDifference.
        //then updating the starting index of the selected group.
        if (diff < minDifference) {
            minDifference = diff;
            startIndex = i;
        }
    }

    //Step 8:creating a new integer array of size m
    //to store the selected packets.
    int[] selectedPackets = new int[m];

    //Step 9:copying the selected m packets from the sorted
    //array into the new array.
    for (int i = 0; i < m; i++) {
        selectedPackets[i] = arr[startIndex + i];
    }

    //Step 10:returning the array containing the selected packets.
    return selectedPackets;
}
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter total number of chocolate packets: ");
    int n = scanner.nextInt();

    int[] packets = new int[n];
    System.out.println("Enter the chocolates in each packet:");
    for (int i = 0; i < n; i++) {
        packets[i] = scanner.nextInt();
    }

    System.out.print("Enter number of students: ");
    int m = scanner.nextInt();

    int[] result = findMinDifference(packets, m);

    if (result != null) {
        int minDiff = result[m - 1] - result[0];
        System.out.println("Selected packets: " + Arrays.toString(result));
        System.out.println("Minimum difference: " + minDiff);
    } else {
        System.out.println("Invalid number of students.");
    }

    scanner.close();
}
//--INPUT--
//Enter total number of chocolate packets: 8
//Enter the chocolates in each packet:
//3 4 1 9 56 7 9 12
//Enter number of students: 5

//--OUTPUT--
//Selected packets: [3, 4, 7, 9, 9]
//Minimum difference: 6


//QUESTIONS:
//1-Why is Merge Sort O(n log n)?
//Merge Sort repeatedly divides the arrays,
//creating \log_2 n levels of recursion. The merge visits and compares every element,
//taking O(n) work per level. Multiplying the two values
//gives the result of O(n \log n).
//
//2-Why is examining the groups O(n)?
//Once the array is sorted, the for loop slides a length m from index 0 to n - m.
//This runs n - m + 1 times, and each iteration performs
//a O(1) subtraction (arr[i + m - 1] - arr[i]), results in a linear O(n) time.