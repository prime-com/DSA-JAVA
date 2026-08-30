package Hashing;
// import java.util.HashMap;

public class HashingBasics {
    public static void main(String[] args) {


    //‼️ HashMap basic implementation

    // HashMap<String , Integer> Name = new HashMap<>();
    
    // Name.put("Tanmay", 21);

    // System.out.println(Name.get("Tanmay"));

    //‼️  HashMap basic implementation from array to hashmap

    // int[] arr = {23,1,65,5,55,45,9,21,34};

    // HashMap<Integer , Integer> Implement = new HashMap<>();

    // for ( int i = 0 ; i < arr.length ; i++) {
       
    //     Implement.put(arr[i],i);
       
    // }
    // System.out.println(Implement.get(55));

    //‼️The Challenge: "The Target Finder"

    // int[] arr = {2,12,33,21,5};
    // int target = 6;

    // HashMap <String , Integer> map = new HashMap<>();

    // for (int i = 0; i < arr.length ; i++) {
    //    if (arr[i] == target * 2) {
    // map.put("Found", i);
    //    }

    // }
   
    // System.out.println(map.containsKey("Found"));

    //‼️ The Challenge: "The Lucky Number Tracker"

    // int[] scores = {12,34,90,54,7,22};
    // int lucky = 7;

    // HashMap<Integer , Integer> map = new HashMap<>();

    // for (int i = 0 ; i < scores.length ; i++) {
    //     if (scores[i] == lucky) {
    //         map.put(lucky, i);
    //     }
    // }
    // System.out.println(map.containsKey(lucky));

    //‼️The Challenge: "The Complement Finder"

    // int[] arr = {12,32,76,23,85,90,2};
    // int target = 95;

    // HashMap<Integer , Integer> map = new HashMap<>();

    // for ( int i = 0; i < arr.length ; i++) {
    //     if ( target - 10 == arr[i]) {
    //         map.put(arr[i], i);
    //     }
    // }
    // System.out.println(map.get(target - 10));

    
    //‼️leetcode Problem #1

    // int[] arr = {1,2,3,4,5};

    // int target = 9;
    
    // HashMap<Integer , Integer> map = new HashMap<>();

    // for (int i = 0 ; i < arr.length ; i++) {
    //     int remaining = target - arr[i];
    //         if ( map.containsKey(remaining) ) {
    //            System.out.println("Indices: " + map.get(remaining) + ", " + i);
    //             break;
    //     }
    //        map.put(arr[i],i);
    // }


    //‼️ in leetcode output #1 problem
    //     class Solution {
    //     public int[] twoSum(int[] arr, int target) {
    //         HashMap<Integer , Integer> map = new HashMap<>();

    //     for (int i = 0 ; i < arr.length ; i++) {
    //         int remaining = target - arr[i];
    //             if ( map.containsKey(remaining) ) {
    //                return new int [] {map.get(remaining) , i };
    //         }
    //            map.put(arr[i],i);
    //     }
    //     return new int[] {};
    //     }
    // }
   


    // ‼️The Challenge: "The Major Element"
    // put the elements in hashmap it there are duplicates and give the output of which comes first maximum time;

    // int[] arr = {4,45,1,3,2,45};
    // HashMap<Integer , Integer> map = new HashMap<>();

    // for ( int i = 0 ; i< arr.length ; i++) {

    //     if (map.containsKey(arr[i])) {
    //         System.out.println("Duplicates :" + arr[i]);
            
    //         break;
    //     }
    //     else {
    //         map.put(arr[i], 1);
    //     }

    // }


    //‼️ #217 LC Contains Duplicates

    // int[] arr = {4,45,1,3,2,45};
    // HashMap<Integer , Integer> map = new HashMap<>();
    // for ( int i = 0 ; i < arr.length ; i++) {
    //     if (map.containsKey(arr[i])) {
    //        // return true;
    //         break;
    //     }
    //     else {
    //         map.put(arr[i],1);
    //     }
    // }

    //‼️ # 219. L.C. Contains Duplicate II 
    // 1. check if there are duplicates or not 2. if yes then take their index values and take their absolute differences if its greater then the k( given ) then return true else false

    // int[] arr = { 1,2,3,1};
    // int k = 3;

    // HashMap<Integer,Integer> map = new HashMap<>();

    // for ( int i = 0 ; i < arr.length ; i++) {
    //     if(map.containsKey(arr[i])) {
    //         int pastIndex = map.get(arr[i]);
    //         int result = Math.abs(i - pastIndex);
            
    //         if ( result <= k) {

    //         return true;
    //         }
    //     }      
    //         map.put(arr[i], i);  
    // }
    // return false;


    // ComeBack / Revision 

    


    }
}
