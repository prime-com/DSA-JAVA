package Arrays;
import java.util.*;
public class practice {
   
     public static void main(String[] args) {
        int curr = 5;
        int[] arr = {2, 3, 9, 10, 15, 1};
        boolean up = true;

        Arrays.sort(arr);                      
       
         List<Integer> res = new ArrayList<>();
        if ( up == true) {
       

        for (int i = 0; i < arr.length; i++)         
            if (arr[i] > curr) res.add(arr[i]);
        
        for (int i = arr.length - 1; i >= 0; i--)     
            if (arr[i] < curr) res.add(arr[i]);
    }
    else {

        for (int i = arr.length - 1; i >= 0; i--)     
            if (arr[i] < curr) res.add(arr[i]);
        
         for (int i = 0; i < arr.length; i++)         
            if (arr[i] > curr) res.add(arr[i]);
    }

        System.out.println(res);
     }
}