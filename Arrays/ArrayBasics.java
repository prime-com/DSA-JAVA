package Arrays;

import java.util.Arrays;
import java.util.ArrayList;

public class ArrayBasics {
    public static void main(String[] args) {
        
        // ‼️ DECLARATION AND INITIALIZATION
        //  int[] arr = {1,1,10,5,1,1,1,30,40,1,1,1,1,50};
        

        // System.out.println(arr[0]);
        // System.out.println(arr[2]);
        // System.out.println(arr.length);

        // ‼️TRAVERSING ARRAY

        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i]);
        // }

        //‼️ UPDATING ELEMENTS 
        // arr[2] = 100;
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i]);
        // }

        // ‼️ ENHANCED FOR LOOP
        // for (int num : arr) {
        //     System.out.println(num);
        // }

        // ‼️Updating array elements and printing the modified array
        // for ( int i = 0; i < arr.length;i++) {
        //     arr[i] = arr[i] + 1;
        // }

        // for ( int num : arr) {
        //     System.out.println(num);
        // }

        //‼️max. num in array

        // int max = arr[0];
        // for ( int i = 1;i < arr.length;i++) {
        //     if ( max < arr[i] ) {
        //         max = arr[i];
        //     }
        // }
        // System.out.println(max);

        //‼️min. num in array
        // int min = arr[0];

        // for ( int i = 1 ; i <  arr.length; i++) {
        //     if ( min > arr[i]) {
        //         min = arr[i];
        //     }
        // }
        // System.out.println(min);

        //‼️ sum of all elements 

        // int sum = 0;
        // for ( int i = 0 ; i < arr.length ; i++) {
        //     sum += arr[i];
        // }
        // System.out.println(sum);

        // ‼️ average of array
        // int sum = 0;
        // for ( int i = 0 ; i < arr.length ; i++) {
        //     sum += arr[i];
        // }
        // System.out.println("average : " + sum/arr.length);

        //‼️ simple linear search
    //     int i = 0;
    //     for ( i = 0 ; i < arr.length ; i++){
    //         if ( arr[i] == 18 ) {
    //             System.out.println("18 is present.");
    //             break;
    //         }
           
    //    } 
    //     if (i == arr.length) {
    //             System.out.println("18 not present");
    //         }

    //‼️ simple linear search with BOOLEAN method

    // boolean IsPresent = false;

    // for ( int i = 0 ; i < arr.length ; i++) {
    //     if ( arr[i] == 18  ) {
    //         IsPresent = true;
    //         break;
    //     }
    // }
    //     if(IsPresent) {
    //         System.out.println("18 is present.");
    //     }
    //     else {
    //         System.out.println("18 is not present.");
    //     }

    // ‼️ to check if the element is present, if yes then print it with index number

    // int i = 0;
    // int index = 0;
    // boolean IsPresent = false;


    // for ( i = 0 ; i < arr.length; i++) {
   
    //     if ( arr[i] == 5 ) {
    //         IsPresent = true;
    //         index = i+1;
    //         break;
    //     }
    // }

    // if ( IsPresent) {
    //     System.out.println("5 is present @index : " + " " + index);
    // }
    // else {
    //     System.out.println("5 is not present.");
    // }

    // ‼️ simple swap
    // int a = 10;
    // int b = 20;

    // int temp = a; 
    
    // a = b;
    
    // b = temp;
   
    // System.out.println(a + " " + b);

    //‼️ reversing an array

    // for (  int left = 0, right = arr.length - 1;left < right ; left++ , right--) {
    //     int temp = arr[left];

    //     arr[left] = arr[right];
    //     arr[right] = temp;  
        
    // }
    // for ( int i = 0 ; i < arr.length ; i++) {
    //     System.out.println(arr[i]);
    // }

    // System.out.println();

    // ‼️ reversing a string (leetcode)

    // char[] s = {'a','e','i','o','u'};

    // for ( int left = 0, right = s.length - 1; left < right ;left++ ,right--) {
    //     char temp = s[left] ;
    //     s[left] = s[right];
    //     s[right] = temp;
    // }
    // for (int i = 0; i< s.length;i++) {
    //     System.out.println(s[i]);
    // }


    // ‼️ second largest element 

    // int[] arr = {10,55,5,20,30,40,50};

   
    // int largest_num = arr[0];
    // int second_largest_num = arr[1];

    
    //     if ( second_largest_num > largest_num) {
    //         int temp = largest_num;
    //         largest_num = second_largest_num;
    //         second_largest_num = temp;
    // }

    // for ( int i = 2 ; i < arr.length ; i++) {        
        
    //     if ( arr[i] > largest_num ) {
    //         second_largest_num = largest_num;
    //         largest_num = arr[i];        
    //     }

    //     else if ( arr[i] > second_largest_num) {
    //         second_largest_num = arr[i];
    //     }  
    // }

    // System.out.println(largest_num + " " + second_largest_num); 


    // ‼️ third largest (leetcode)

    // int[] arr = {10,5,51,20,30,40,50};

    // if ( arr.length == 1) {
    //     System.out.println(arr[0]);
    //     return;
    // }
    // else if ( arr.length == 2) {
    //     if ( arr[1]> arr[0]) {
    //         int temp = arr[0];
    //         arr[0] = arr[1];
    //         arr[1] = temp;
    //     }
    //     System.out.println(arr[0] + " " + arr[1]);
    // }
   
    // int largest_num = arr[0];
    // int second_largest_num = arr[1];
    // int third_largest_num = arr[2];
   
    // if ( second_largest_num > largest_num) {
    //     int temp = largest_num;
    //     largest_num = second_largest_num;
    //     second_largest_num = temp;
    // }

    // if (third_largest_num > largest_num) {
    //     int temp = largest_num;
    //     largest_num = third_largest_num;
    //     third_largest_num = temp;
    // }

    //  if (third_largest_num > second_largest_num ) {
    //     int temp = second_largest_num;
    //     second_largest_num = third_largest_num;
    //     third_largest_num = temp;
    //  }

    //   if (second_largest_num == largest_num) {
    // second_largest_num = -1; 
    // }
    // if (third_largest_num == second_largest_num || third_largest_num == largest_num) {
    // third_largest_num = -1;
    // }


    // for ( int i = 3 ; i < arr.length ; i++) {   
    //     if (arr[i] == largest_num || arr[i] == second_largest_num || arr[i] == third_largest_num) {
    //     continue; 
    // }     
        
    //     if ( arr[i] > largest_num ) {
    //         third_largest_num = second_largest_num;
    //         second_largest_num = largest_num;
    //         largest_num = arr[i];        
    //     }

    //     else if ( arr[i] > second_largest_num ) {
    //         third_largest_num = second_largest_num;
    //         second_largest_num = arr[i];
    //     }  
    //     else if ( arr[i] > third_largest_num) {
            
    //         third_largest_num = arr[i];
    //     }
    // }

    // System.out.println(largest_num + " " + second_largest_num + " " + third_largest_num); 



    // ‼️ to check if the array is monotonic or not

    // int[] arr = {10,5,51,20,30,40,50};

    // boolean ascending = true;
    // boolean descending = true;

    // for ( int i = 0 ; i < arr.length - 1 ; i++) {
    //     if ( arr[i] > arr[i+1] ) {
    //         ascending = false;
                  
    //     }  
    //     else if ( arr[i] < arr[i+1]) {
    //         descending = false;
    
    //     }  
    //     if (!ascending && !descending) {
    //         break;
    //     }  
          
    // }
    
    // if ( ascending ) {
    //     System.out.println("ascending order");
    //     }

    // else if ( descending) {
    //     System.out.println("descending order");
    // }
    // else  {
    //     System.out.println("not in order");
    //     }  
   
    //  return ascending || descending;  //⚠️ THIS IS USED IF WE WANT TO RETURN TURE OR FALSE.(CHANGE - PUBLIC STATIC VOID -> PUBLIC BOOLEAN)


    //‼️ moves 0 in last of array

    // int[] arr = {0,1,0,3,12};
    // int writeCounter = 0;

    // for ( int i = 0 ; i < arr.length ; i++) {
    //     if ( arr[i] != 0) {
    //         arr[writeCounter] = arr[i] ;
    //         writeCounter++;
    //     }

    // }
    //  for ( ; writeCounter < arr.length ;writeCounter++) {
    //         arr[writeCounter] = 0;                 
    //     }
    //     System.out.println(java.util.Arrays.toString(arr));


    //‼️ #1st leetcode problem(two sum) [nested loop]
    // int[] arr = {4,43,8,12,32,9,13};

    // int target = 170;

    // for ( int i = 0 ; i < arr.length ; i++) {
    //     for (int j = i +1 ; j < arr.length ; j++) {
    //         if ( arr[i] + arr[j] == target) {
    //             System.out.println(i + " " + j);
    //     }

    //     }
        
    // }

    //‼️  prefix question (Array)
    // create a array for the addition from x to y ( without 2nd loop )

    // int[] arr1 = {1,2,3,4,5};
    // int[] arr2 = new int[arr1.length];

    // int index1 = 1;
    // int index2 = 4;

    // int sum = 0;
    // int finalRes = 0;
    // for ( int i = 0; i < arr1.length ; i++) {
       
    //     // addition logic here

    // sum += arr1[i];
    // arr2[i] = sum;

    // }
    // finalRes = arr2[index2] - arr2[index1-1];
    // System.out.println(finalRes);

    // System.out.println(java.util.Arrays.toString(arr2));


    // ‼️ #1480 L.C. 
    // class Solution {
    // public int[] runningSum(int[] arr1) {
    // int sum = 0;
    // int finalRes = 0;
    // int[] arr2 = new int[arr1.length];

    // for ( int i = 0 ; i < arr1.length ; i++) {
    //     sum += arr1[i];
    //     arr2[i] = sum;
    // }
    // return arr2;
    // }
    // }

    

    // come back !!!!
    // 121 LC Pre practice


//   int min = arr[0];
//   int MaxProfit = 0;
//   for ( int i = 1 ; i < arr.length ; i++) {
//     int profit = arr[i] - min;
//     if ( profit > MaxProfit) {
//         MaxProfit = profit;
//     }
//     if (arr[i] < min) {
//         arr[i] = min;
//     }
//  }
//   System.out.println(MaxProfit);

// int max = arr[0];
// for ( int i = 0 ; i < arr.length ; i++) {
//     if (arr[i] > max) {
//         max = arr[i];
//     }
//     System.out.println(max);
// }

// int min = arr[0];
// for ( int i = 0 ; i < arr.length ; i++) {
//     if (arr[i] < min) {
//         min = arr[i];
//     }
//     System.out.println(min);
// }

// int min = arr[0];
// int MaxDiff = 0;

// for ( int i = 1 ; i< arr.length ; i++) {
//     int profit = arr[i] - min;
//     if (profit > MaxDiff) {
//         MaxDiff = profit;
//     }
//     if (arr[i] < min) {
//         min = arr[i];
//     }

// }
// System.out.println(MaxDiff);    


// int currentsum = arr[0];
// int maxsum = arr[0];

// for ( int i = 1 ; i < arr.length ; i++) {
//    if (currentsum + arr[i] > arr[i] ) {
//     currentsum = currentsum + arr[i];
//    }
//    else {
//     currentsum = arr[i];
//    }
//    if (currentsum > maxsum) {
//     maxsum = currentsum;
//    }

// }
//  System.out.println(maxsum);

// int n = 99;
// int sum = 0;
// int product = 1;
// int fin = 0;
// int original = n;

// while(n > 0)  {
//     int digit = n % 10;
//     sum+= digit;
//     product *= digit;
//     n = n /10;
// }
// fin = product + sum;


// System.out.println(original % fin == 0);


// ‼️LC 485

// int max = 0;
// int currentmax = 0;
// for ( int i = 0; i < arr.length  ; i++) {
//     if (arr[i] == 1) {
//     currentmax++;
//     }
//     else  {
//  currentmax = 0;
//     }
//     if (currentmax > max) {
//  max = currentmax;
//     }
// }
// System.out.println(max);


// ‼️ lC 3902 

// int[] arr = {5,0,1,4};
// int k = 3;

// int max = arr[0];
// int resultIndex = -1;

// for (int i = 0; i < arr.length; i++) {
   
//     if (arr[i] > max) {
//         max = arr[i];
//     }

//     int min = arr[i];
//     for (int j = i + 1; j < arr.length; j++) {
//         if (arr[j] < min) {
//             min = arr[j];
//         }
//     }

   
//     if (max - min <= k) {
//         resultIndex = i;
//         break; 
//     }
// }

// System.out.println(resultIndex); 

// ‼️ LC 209 Brute force approach
// class Solution {
//     public int minSubArrayLen(int target, int[] nums) {
//    int length = nums.length +1;

//     for ( int i = 0 ; i < nums.length ; i++) {
//          int sum = 0;
//         for ( int j = i ; j < nums.length  ; j++) {
//             sum += nums[j];
//          int currLength = j - i +1;
//         if ( sum >= target && currLength < length ) {  
//         length = currLength;
//         }
//         }
//     }
//     if (length == nums.length + 1) {
//     return 0;
// }

// return length;
//     }
// }
   
//‼️ LC 1295 
// int[] arr = {12,234,2,4,6578};
// int even_counter = 0;

// for ( int i = 0 ; i < arr.length ; i++ ) {
// int number = arr[i];
// int counter = 0;

//   while (number > 0) {

//     number = number / 10;
//     counter++;

//   }
//   if ( counter % 2 == 0) {
// even_counter++;
//   }
   
// }

// System.out.println(even_counter);


// LC 1299

//     int[] arr = {17,18,5,4,6,1};

//     for( int i = 0 ; i < arr.length -1; i++) {
//         int greatest = arr[i+1];
//         for (int j = i +1 ; j < arr.length ; j++) {

//             if ( arr[j] > greatest ) {
//                 greatest = arr[j];

//             }
//         }
// System.out.println(greatest);

//     }
// System.out.println("-1");

// ‼️LC 977 

//     int[] arr = {-4,-1,0,3,10}; 

//     int left = 0;
//     int right = arr.length -1;
// int[] result = new int[arr.length];
// int resultIndex = arr.length - 1;
//    while (left <= right) {
//     int leftSquare = arr[left] * arr[left];
// int rightSquare = arr[right] * arr[right];


//    if (leftSquare > rightSquare){
//    result[resultIndex] = leftSquare;
//     left++;
//    }
//    else {
//    result[resultIndex] = rightSquare;
//     right--;
//    }
//    resultIndex--;
//    }
// System.out.println(Arrays.toString(result));

// ‼️ LC 643
// int[] nums = {1,2,3,0,0,0,1};
// int k = 4;

// int maxSum = Integer.MIN_VALUE;

//         for (int i = 0; i <= nums.length - k; i++) {

//             int sum = 0;

//             for (int j = i; j < i + k; j++) {
//                 sum += nums[j];
//             }

//             if (sum > maxSum) {
//                 maxSum = sum;
//             }
//         }

//        System.out.println((double) maxSum / k);

// ‼️ LC 1343 

//     int[] arr = {2,2,2,2,5,5,5,8};
//     int k = 3;
//     int t = 4;

//     int counter = 0;
//     int sum = 0;

//     for ( int i = 0 ; i < k ; i++) {
//          sum += arr[i];
       
//     }
//       if ( sum/k >= t) {
//             counter++;
//          }

//     for ( int i = k ; i < arr.length ; i++) {
//         sum = sum - arr[i-k] + arr[i];
//         if (sum/k >= t) {
//             counter++;
//         }
//     }
// System.out.println(counter);

// ‼️ LC 713

//     int[] arr = {10,5,2,6};

//     int counter = 0;
//     int k = 100;
//     int multiple = 1;
//     int left = 0;
   
//     for ( int i = 0 ; i < arr.length ; i++) {
//         multiple = multiple * arr[i];
      
//        while ( multiple >= k) {

//             multiple = multiple / arr[left];
//             left++;
//         }
//         counter = counter + (i - left + 1);
       
//     }
// System.out.println(counter); 


// LC 1342 

// int n = 12; 
// int num = n;

// int counter = 0;
// for ( int i = 0 ; i < num ; i++ ) {
//     if ( n % 2 == 0) {
//         n = n / 2;
//         counter++;
//     }
//     else {
//         n = n -1;
//         counter++;
//         if ( n == 0) {
//             break;
//         }
//     }
// }
// System.out.println(counter);


// ⚠️ array in array ‼️ 2D array

// int[] [] arr = { {1,3,2},{2,4,5} , {5,6,7} , {7,8,9}};
    
    // for ( int i = 0 ; i < arr.length ; i++) {
    //     for ( int j = 0 ; j < arr[i].length ; j++) {
    
    //         if ( j == 0) {
    //         System.out.print("start:" + arr[i][j] + " ");
    //         }
           
    //         if ( j == arr[i].length -1 ){
    //             System.out.println("end:" + arr[i][j]);
    //         }
            
    //         }
    //     }
    //⚠️ does the same shiii as above

//         for (int i = 0; i < arr.length; i++) {
//     System.out.println("Start: " + arr[i][0] + ", End: " + arr[i][arr[i].length - 1]);
// }


// ‼️ LC 56 

// int[] [] arr = { {1,3} , {2,6} , {8,10} , {15,18}};
// int i = 0;

// int length = arr.length;

// while (i < length - 1) {

//     if (arr[i][1] >= arr[i + 1][0]) {

//         // Find the larger end
//         if (arr[i + 1][1] > arr[i][1]) {
//             arr[i][1] = arr[i + 1][1];
//         }

//         // Remove arr[i + 1] by shifting everything left
//         for (int j = i + 1; j < length - 1; j++) {
//             arr[j] = arr[j + 1];
//         }

//         length--;
//     }
//     else {
//         i++;
//     }
// }

// // Print the merged intervals
// for (int j = 0; j < length; j++) {
//     System.out.println(Arrays.toString(arr[j]));
// }

 // ‼️LC 1672
//     int [] [] arr = { {1,5},{7,3},{3,5}};

//     int maxSum = 0;
//     for ( int i = 0 ; i < arr.length ; i++) {
//         int currSum = 0;
//         for ( int j = 0 ; j < arr[i].length; j++ ) {

//             currSum = currSum + arr[i][j];
//         }
//         // System.out.println(currSum);
//         if (currSum > maxSum) {
//             maxSum = currSum;
//         }
//     }
// System.out.println(maxSum);

// ‼️ LC 832
//     int [] [] arr = {{1,0,1,1,0,0,1} , {1,0,0,0}  } ;
//    for (int i = 0; i < arr.length; i++) {

//     int left = 0;
//     int right = arr[i].length - 1;

//     while (left < right) {

//         int temp = arr[i][left];

//         arr[i][left] = arr[i][right];

//         arr[i][right] = temp;

//         left++;
//         right--;
//     }
// }
// for (int i = 0; i < arr.length; i++) {
//     for (int j = 0; j < arr[i].length; j++) {
//         if ( arr[i][j] == 0) {
//             arr[i][j] = 1;
//         }
//         else {
//              arr[i][j] = 0;
//         }
//         System.out.print(arr[i][j] + " ");
//     }
//     System.out.println();

// }

// ‼️ LC 566 
// int [] [] arr = {{1,12,2} , {3,4,1} ,{3,4,1}};
// int r = 1;
// int c = 9;

// int req = r * c;
// int got = 0;
// int index = 0;
//   for ( int i = 0 ; i < arr.length ; i++) {
//         for ( int j = 0 ; j < arr[i].length ; j++) {        
//             got++;  
//             }    
//         }
//          if (got != req) {
//             System.out.println(arr);
//            }

//         else {
//             int[][] result = new int[r][c];

//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[i].length; j++) {

//             int row = index / c;
//             int col = index % c;

//             result[row][col] = arr[i][j];
//             index++;

//             System.out.println(result[row][col]);
//         }
//     }

//            }


// ‼️ LC 605

// int [] arr = {0,0,1,0,0 };
// int n = 2;

//  if ( arr[0] == 0 && arr[1] == 0) {
//         n -= 1;  
//         arr[0] = 1; 
//     }

//     for (int i = 1 ; i < arr.length -1 ; i++) {
//    if ( arr[i] == 0 && arr[i-1] == 0 && arr[i+1] == 0) {
//     n -= 1;
//     arr[i] = 1;
//    }
// }
//   int i = arr.length - 1;

// if (arr[i] == 0 && arr[i-1] == 0) {
//     n--;
//     arr[i] = 1;
// }

//    if ( n <= 0) {
//     System.out.println("true");
//    }
//    else {
// System.out.println("flase");
//    }

// ‼️LC 674

// int[] arr = {1,3,5,4,7};
// int lcis = 1;
// int curr_lcis = 1;
// for ( int i = 0 ; i < arr.length -1 ; i++) {
    
//     if ( arr[i] < arr[i+1]) {
//         curr_lcis += 1;
//     }
//     else {
//         curr_lcis = 1;
//     }

//     if ( curr_lcis >= lcis) {
//         lcis = curr_lcis;
//     }
//     if ( lcis == 0) {
//         lcis = 1;
//     }
// }
// System.out.println(lcis);

// ‼️ LC 448 (brute force approach)

// int[] arr = {4,3,2,7,8,2,3,1};

// ArrayList<Integer> ans = new ArrayList<>();
// int n = arr.length ;
// for ( int i = 1 ; i <= n  ; i++) {
// boolean found = false;
//     for ( int j = 0 ; j < arr.length ; j++) {
//        if (arr[j] == i) {
//         found = true;
//         }
// }
//  if (!found) {
//     ans.add(i);
//         }
//     }
// System.out.println(ans);


// ‼️ LC 27
// int [] arr1 = {1,2,3,0,0,0};
// int m  = 3;
// int [] arr2 = {2,5,6};
// int n = 3;

// int i = m - 1;
// int j = n - 1;

// int k = m + n -1;

// while (i >= 0 && j >= 0 ) {
//     if (arr1[i] < arr2[j]) {
//         arr1[k] = arr2[j];
       
//         j--;
//         k--;
//     }
//    else if ( arr1[i] >= arr2[j]) {
//          arr1[k] =arr1[i];
//         i--;
//         k--;
//     }
// }

// while (j >= 0) {
//     arr1[k] = arr2[j];
//     j--;
//     k--;
// }
// System.out.println(Arrays.toString(arr1));



// ‼️ LC 3727

// int[] nums = {1,2,3};

// for (int i = 0; i < nums.length; i++) {
//     nums[i] = Math.abs(nums[i]);
// }

// Arrays.sort(nums);

// int[] result = new int[nums.length];
//     int k = 0 ;
// int left = 0;
// int right = nums.length - 1;

// for (; left < right; left++, right--) {
    

//     result[k] = nums[right];
//     k++;
//     result[k] = nums[left];
//     k++;
   
// }
// if (left == right) {
//     result[k] = nums[left];
// }
// int sum = 0;

// for (int i = 0; i < result.length; i++) {
//     int square = result[i] * result[i];
//     if (i % 2 == 0) {
//         sum += square;
//     } else {
//         sum -= square;
//     }
// }

// System.out.println(sum);

// ‼️ LC 3551

// int [] arr = {3,1,2};


// int [] narr = Arrays.copyOf(arr, arr.length);

// for ( int i = 0 ; i < arr.length; i++) {
// int sum = 0;
// int temp = arr[i];
// while ( temp > 0) {
//     int digit = temp % 10;
//     sum += digit;
//     temp = temp/10;
// }
// narr[i] = sum;
// System.out.println(sum);
// }
//    int max = narr[0];
//    int min = narr[0];
// for ( int i = 0 ; i < narr.length; i++) {
 
//     if (narr[i] > max) {
//         max = narr[i];
//     }
//     if (narr[i] < min) {
//         min = narr[i];
//     }
// }
// int swap = 0;
// for (int i = 0; i < narr.length - 1; i++) {
//     int minIndex = i;
    
//     for (int j = i + 1; j < narr.length; j++) {
//         if (narr[j] < narr[minIndex] || (narr[j] == narr[minIndex] && arr[j] < arr[minIndex])) {
//             minIndex = j;
//         }
//     }
    
//     if (minIndex != i) {
//         int tempSum = narr[i];
//         narr[i] = narr[minIndex];
//         narr[minIndex] = tempSum;

//         int tempArr = arr[i];
//         arr[i] = arr[minIndex];
//         arr[minIndex] = tempArr;
        
//         swap++;
//     }
// }
// System.out.println(swap);


// ‼️ LC 1588 ⚠️remaining 
//     int [] arr = {1,2,3,4,5};
//     int c_sum = 0;
//     int total = 0;

//     for ( int i = 0 ; i < arr.length ; i++ ) {


//         if (i < 2) {
//         c_sum = arr[i] + arr[i+1] + arr[i+2] + arr[i+3];
//         total += c_sum;
//     System.out.println(c_sum); 
//     }
//     }
//    System.out.println(total);

// Sliding problems
// int[] arr  = {3,1,0,1,0,1,5};
// int k = 4;
// int sum = 0;

// for ( int i = 0 ; i < k ;i++) {
//     sum = sum + arr[i];
// }
// int max = sum;
// for ( int i = 1 ; i <= arr.length - k; i++) {
//     sum = sum - arr[i-1] + arr[i + k -1];
//     if (sum > max) {
//         max = sum;
//     }
// }
// System.out.println(max);

// int[] arr = {0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1};
// int left = 0;
// int zero = 0;
// int maxLength = 0;
// int k = 3;
// for (int right = 0; right < arr.length; right++) {
//     if (arr[right] == 0) {
//         zero++;
//     }
//     while (zero > k)  {
//         if (arr[left] == 0) {
//             zero--;
//         }
//         left++;
//     }
//     int length = right - left +1;
//     if (length > maxLength) {
//         maxLength = length;
//     }
// }
//  System.out.println(maxLength);

// ‼️ LC 11 

int [] height = {1,8,6,2,5,4,8,3,7};

 int left = 0;
        int right = height.length - 1;
        int maxArea = 0;

        while (left < right) {
            int minHeight = Math.min(height[left], height[right]);
            int distance = right - left;
            int currArea = minHeight * distance;

            if (currArea > maxArea) {
                maxArea = currArea;
            }

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

System.out.println(maxArea);;


}
} 