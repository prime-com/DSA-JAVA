package Hashing;
// import java.util.HashMap;

import java.util.HashMap;
import java.util.HashSet;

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


    //‼️ LC 217 Contains Duplicates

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

    //‼️ LC 219 Contains Duplicate II 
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


//‼️ LC 1207

//   int [] arr = {1,2,1,1,3};

//   HashMap <Integer , Integer> map = new HashMap<>();
//   for ( int i =0 ;i < arr.length ; i++) {
//     if ( map.containsKey(arr[i])) {
//         map.put(arr[i], map.get(arr[i]) + 1);
//     } else {
//         map.put(arr[i], 1);
//     }
//   }

//   HashSet <Integer> set = new HashSet<>();
//   boolean unique = true;
//   for (int frequency : map.values()) { // map.values() -> we only check the values no need for checking index/their position
//     if (set.contains(frequency)) { // .contains check if the frequency already exist or not in the hashset
//        unique = false; // of yes then break
//         break;
//     }
//     set.add(frequency); // if not then we add that in our hashset
// }
// System.out.println(unique);

// ⚠️ LEARNING HASHMAP WITH HASHSET
//⛔️ set not contains any duplicates!!!
// int[] arr = {4, 7, 4, 9, 7, 2};

// HashMap<Integer,Integer> map = new HashMap<>();
// HashSet <Integer> set = new HashSet<>();

// map.put(1,11);
// map.put(2,22);
// map.put(3,1);

// set.add(map.get(1));
// set.add(map.get(2));
// set.add(map.get(3));

// System.out.println(set.size());

// 🎯practice question

// 1
// int[] arr= {4,7,4,2};

// HashSet <Integer> set = new HashSet<>();

// for(int i = 0 ; i < arr.length; i++) {
//     set.add(arr[i]);
// }
// System.out.println(set.contains(4) ? "found" : "no");

//2
// int [] arr= {3, 6, 3, 8, 6, 3, 9};

// HashMap <Integer, Integer> map = new HashMap<>();

// for (int i = 0 ; i < arr.length; i++) {
//    if (map.containsKey(arr[i])) {
//     map.put(arr[i] , map.get(arr[i] ) + 1);
//    }
//    else {
//     map.put(arr[i],1);
//    }
    
// }
// System.out.println(map.get(6));

// ‼️ LC 202

// int n = 19;

// HashSet <Integer> set = new HashSet<>();
// boolean Happy = true;
// while (n != 1) {
//     if(set.contains(n)) {
//         Happy = false;
//         break;
//     }
//     set.add(n);

// int sum = 0;
// int current = n;
// while(current > 0) {

//     int digit = current % 10;
//     sum = sum + digit * digit;
//     current = current /10;
// }
// n =sum;
// }
// System.out.println(Happy);

// ‼️ LC 290

// String pattern = "abba";
// String s = "tan may may tan";

// HashMap <Character , String> map = new HashMap<>();
// HashSet<String> set = new HashSet<>();

// String[] words = s.split(" ");

// if ( pattern.length() != words.length) {
// System.out.println("false");
// return ;
// }

// for (int i = 0 ; i < pattern.length(); i++) {
//     char ch  = pattern.charAt(i);
//     String word = words[i];
//     if (map.containsKey(ch)) {
//     if (!map.get(ch).equals(word)) {
//         System.out.println("false");
//         return;
//     }
// }
// else {
//     if (set.contains(word)) {
//         System.out.println("false");
//         return;
//     }

//     map.put(ch, word);
//     set.add(word);
// }
// }
// System.out.println("true");

// ‼️ LC 804

String[] morse = {
    ".-", "-...", "-.-.", "-..", ".", "..-.",
    "--.", "....", "..", ".---", "-.-", ".-..",
    "--", "-.", "---", ".--.", "--.-", ".-.",
    "...", "-", "..-", "...-", ".--", "-..-",
    "-.--", "--.."
};

String[] words = {"gin","zen","gig","msg"};
HashSet <String> set = new HashSet<>();

for (int i =0 ;i < words.length;i++) {
    String code = "";

    for ( int j = 0;j < words[i].length();j++) {
        char ch = words[i].charAt(j);
        code  = code + morse[ch - 'a'];
    }
    set.add(code);
}
System.out.println(set.size());

    } 
}
