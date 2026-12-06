package Stack;
import  java.util.*;

public class stack {


     //⚠️ PUSH AT THE BOTTOM OF STACK
        // USING RECURSION
    // public static void pushAtBotttom(int data,Stack<Integer> s) {
    //     if (s.isEmpty()) {
    //         s.push(data);
    //         return ;
    //     }
    //     int top = s.pop();
    //     pushAtBotttom(data,s);
    //     s.push(top);
    // }

    //⚠️ reversing a stack
    // public static void revese(Stack<Integer> s) {
    //     if(s.isEmpty()) {
    //         return ;
    //     }
    //     int top = s.pop();
    //     revese(s);
    //     pushAtBotttom(top, s);
    // }
    // public static void main(String[] args) {
    
        // ⚠️ BASIC STACK
        // Stack<Integer> s = new Stack<>();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        
        // pushAtBotttom(4, s);
        // revese(s);

        // while (!s.isEmpty()) {
        //     System.out.println(s.peek());
        //     s.pop();
        // }  

        // ‼️ LC Starts 1047

       
        public static void main(String[] args) {
        String str = "abbaca";

        Stack<Character> s = new Stack<>();

       for (int i = 0 ; i < str.length(); i++) {
        char ch = str.charAt(i);
       

        if (!s.isEmpty() && s.peek() == ch) {
            System.out.println("match:" + ch);
            s.pop();
        }
        else {
            s.push(ch);
            System.out.println("no match" + ch);
        }
        
    
       }
       System.out.println(s);

      

        
    }
}
