package Strings;

public class StringsBasics {
    public static void main(String[] args) {
        
    // String palindrome = "A man , a plan , a canal:Panama";

    // int counter = 0;

    // ‼️Basics of String 
//    for ( int i = 0 ; i < name.length() ; i++) {
//         if ( name.charAt(i) == 'a') {
//             counter++;
//     }
//     System.out.println(name.charAt(i));
// }
//     System.out.println(counter);


// ‼️ LC 771 ~ (similar)
//    for ( int i = 0 ; i < name.length() ; i++) {
//        for ( int j = i+1 ; j < name.length() ; j++) {
//         if (name.charAt(i) == name.charAt(j)) {
//             counter++;
//         }
//        }
    
//     }
//     System.out.println(counter);

//  ‼️ LC 387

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


// ‼️LC 520 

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


// ‼️LC 242 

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


// ‼️LC 125 valid palindrome

// String cleanText = palindrome.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
//  boolean isPalindrome = true;
//     for ( int left = 0 , right = cleanText.length() -1; left < right ; left++,right-- ) {
       

//         if ( cleanText.charAt(left) != cleanText.charAt(right)) {
            
//             isPalindrome = false;

//             break;
//         }
//     }
//      System.out.println(isPalindrome);

//‼️ LC 3498

// String input = "abc";
// int ans = 0;
// for ( int i = 0 ; i < input.length() ; i++) {
//     char ch = input.charAt(i);
//     int value  = 'z' - ch +1;
//     int position = i + 1;

//     ans += position * value;
   
// }
// System.out.println(ans);


//‼️LC 383

// String ran = "aa";
// String mag = "aab";

// boolean possible = true;
// for ( int i = 0 ; i < ran.length(); i++) {  
//    boolean found = false;
//     for ( int j = 0 ; j < mag.length() ; j++) { 
//         if (ran.charAt(i) == mag.charAt(j)) {
//             found = true;
//             mag = mag.substring(0, j) + mag.substring(j + 1);
//             break; 
//         }        
// }
//         if (!found){
//             possible = false;
//             break;
//     }  
//         }
// System.out.println(possible);

//‼️ LC 844

// String s = "##";
// String t = "a";

//     for ( int i = 0 ; i < s.length(); i++) {
//         if ( s.charAt(i) == '#') {
//             if (i == 0 ) {
//                 s = s.substring(0,i) + s.substring(i + 1);
//                 i--;
//             }
//             else {
//                   s = s.substring(0,i - 1) + s.substring(i + 1);
//                   i -= 2;
//             }         
//         }        
//     }
//      for ( int i = 0 ; i < t.length(); i++) {
//         if ( t.charAt(i) == '#') {
//             if (i == 0 ) {
//                 t = t.substring(0,i) + t.substring(i + 1);
//                 i--;
//             }
//             else {
//                   t = t.substring(0,i - 1) + t.substring(i + 1);
//                   i -= 2;
//             }        
//         }
//     }
//    System.out.println(s.equals(t));
//    System.out.println(s);
//    System.out.println(t);

//‼️ LC 392

// String s = "abc";
// String t = "sadscb";


// boolean possible = true;
// for ( int i = 0 ; i < s.length() ; i ++ ) {
    

// boolean found = false;
//             for ( int j = 0 ; j < t.length(); j++) {
//                 if ( s.charAt(i) == t.charAt(j)) {
//                     found = true;
//                     t = t.substring(j + 1);
//                     break;
//                 }
//             }
//             if(!found) {
//               possible = false;

//                     break;
//                 }
//         }
//   System.out.println(possible);

// ‼️ LC 1455
// String sen = "i love eating burger";
// int word_counter = 1;
// String tofind = "burg";

// boolean possible = false;

// for (int i = 0; i < sen.length(); i++) {

//     if (sen.charAt(i) == ' ') {
//         word_counter++;
//     }

//     if ((i == 0 || sen.charAt(i - 1) == ' ')
//             && sen.charAt(i) == tofind.charAt(0)) {

//         boolean found = true;

//         for (int j = 0; j < tofind.length(); j++) {

//             if (i + j >= sen.length()
//                     || sen.charAt(i + j) != tofind.charAt(j)) {

//                 found = false;
//                 break;
//             }
//         }

//         if (found) {
//             possible = true;
//             System.out.println(word_counter);
//             break;
//         }
//     }
// }

// if (!possible) {
//     System.out.println(-1);
// }

// String st = "())(()())";
// int max = 0 ;
// int cur_max = 0;
// int open = 0;
// for ( int i = 0 ; i < st.length() ; i++) {
   

     
//      if ( i > 0 && st.charAt(i) == ')' && st.charAt(i-1) == '(') {
//         cur_max += 2;
     
//     st = st.substring(0, i - 1) + st.substring(i + 1);

//        i -= 2;
//        if (i < 0) {
//     i = 0;
// }


//  if (st.charAt(i) == '(') {
//     open++;
// }
// else {
//     if (open > 0) {
//         open--;
//         cur_max += 2;
//     }
//         else {
//         cur_max = 0;
//     }
// }

//         if ( cur_max > max) {
//             max = cur_max;
//         }
//     }
//     else if (i > 0 && st.charAt(i) ==')' && st.charAt(i-1) != '(') {
//         cur_max = 0;
//     }
   
// }
// System.out.println(max);


// ‼️ LC 1021

// String s = "(()())(())(()(()))";
// int oo = 0;
// int io = 0;

// for ( int i=0 ; i< s.length() ; i++) {
//     if (s.charAt(i) == '(' && oo == 0) {
//        s = s.substring(0, i) + s.substring(i + 1);
//           i--;
//         oo++;   
//     }
//     else if (s.charAt(i) == '(' && oo >= 1){
//         io++;
//     }
//     else if (s.charAt(i) == ')' && io > 0)  {
//         io--;
//     }
//     else if (s.charAt(i) == ')' && io == 0) {
//     s = s.substring(0, i) + s.substring(i + 1);
//     oo--;
//     i--;
// }
// }
// System.out.println(s);

// same question but with ⚠️ StringBuilder

// String s = "(()())(())(()(()))";

// StringBuilder sb = new StringBuilder(s);
// int oo = 0;
// int io = 0;

// for (int i = 0; i < sb.length(); i++) {
//   if (sb.charAt(i) == '(' && oo == 0) {
//      sb.deleteCharAt(i);
//      i--;
//      oo++;
//   }
//   else if (sb.charAt(i) == '(' && oo >= 1) {
//     io++;
// }
// else if (sb.charAt(i) == ')' && io > 0) {
//     io--;
// }
// else if (sb.charAt(i) == ')' && io == 0) {
//     sb.deleteCharAt(i);
//     i--;
//     oo--;
// }
// }
// System.out.println(sb);

// ‼️ LC 1541

// String s = ")(())())";
//   int ans = 0;
//         int need = 0;

//         for (int i = 0; i < s.length(); i++) {
//             if (s.charAt(i) == '(') {
//                 if (need % 2 == 1) {
//                     ans++;
//                     need--;
//                 }
//                 need += 2;
//             } else {
//                 need--;

//                 if (need < 0) {
//                     ans++;
//                     need = 1;
//                 }
//             }
//         }

//         System.out.println(ans + need);

String w1 = "abas";
String w2 = "de";

String fin = "";
int up = 0;
int down = 0;
for ( ; up < w1.length() && down < w2.length() ; up++, down++) {
    StringBuilder sb = new StringBuilder(fin);
    sb.append(w1.charAt(up));

    sb.append(w2.charAt(down));

    fin = sb.toString();
}
while (up < w1.length()) {
    fin += w1.charAt(up);
    up++;
}

while (down < w2.length()) {
    fin += w2.charAt(down);
    down++;
}
System.out.println(fin);
    }   
}
