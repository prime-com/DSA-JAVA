package Strings;

public class StringsBasics {
    public static void main(String[] args) {
        
    String palindrome = "A man , a plan , a canal:Panama";

    // int counter = 0;

    // ‼️Basics of String 
//    for ( int i = 0 ; i < name.length() ; i++) {
//         if ( name.charAt(i) == 'a') {
//             counter++;
//     }
//     System.out.println(name.charAt(i));
// }
//     System.out.println(counter);


// lc 771 ~ (similar)
//    for ( int i = 0 ; i < name.length() ; i++) {
//        for ( int j = i+1 ; j < name.length() ; j++) {
//         if (name.charAt(i) == name.charAt(j)) {
//             counter++;
//         }
//        }
    
//     }
//     System.out.println(counter);

// lc 387

// int uniqueschar = -1;
//    for ( int i = 0 ; i < name.length() ; i++) {
//     boolean isRepeat = false;

//        for ( int j = 0 ; j < name.length() ; j++) {

//         if (i!= j && name.charAt(i) == name.charAt(j)) {
//             isRepeat = true;
//             break;
//         }
       
       
//        }
//         if (!isRepeat) {
//             uniqueschar = i;
//             break;
//         }
       
           
//     }
//      if (uniqueschar != -1 ) {
//         System.out.println(uniqueschar);

//         }
//         else {
//             System.out.println("not found");
//         }


// 520 LC.

// int Lcounter = 0;
// int Ucounter = 0;
// boolean format = false;

    
//     for ( int i = 1 ; i < name.length() ; i++) {
       
       
//         if ( Character.isLowerCase(name.charAt(i))) {
//             Lcounter++;
//         }
//         if ( Character.isUpperCase(name.charAt(i))) {
//             Ucounter++;
//         }

//     } 

//         if ( Character.isUpperCase(name.charAt(0)) && ( Ucounter >= name.length() - 1 ) ||  Lcounter >= name.length() -1 ){
//             format = true;
//         }
//         else if ( Character.isLowerCase(name.charAt(0)) && ( Ucounter < 1 ) || Lcounter >= name.length() -1) {
//             format = true;
//         }
     
// System.out.println(format);


// 242 LC

// String naam = "a";

// if ( naam.length() == name.length()) {
//     for ( int i = 0 ; i < name.length(); i ++) {
//         boolean isAnagram = false;

//         for ( int j = 0 ; j < naam.length() ; j++) {
//             if ( name.charAt(i) == naam.charAt(j)) {
//                naam = naam.substring(0, j) + naam.substring(j + 1);
//                 isAnagram = true;
//                 break;
//             }
//         }
//          if (!isAnagram)  {
//                 System.out.println("not an annagram");
//                 return;
//             } 
//     }
//     System.out.println("is anagram");
// }

// else {
//     System.out.println("not an annagram");
// }


// LC 125 valid palindrome

String cleanText = palindrome.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
 boolean isPalindrome = true;
    for ( int left = 0 , right = cleanText.length() -1; left < right ; left++,right-- ) {
       

        if ( cleanText.charAt(left) != cleanText.charAt(right)) {
            
            isPalindrome = false;

            break;
        }
    }
     System.out.println(isPalindrome);

     

    }   
}
