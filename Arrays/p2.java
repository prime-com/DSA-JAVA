package Arrays;
public class p2 {
    public static void main(String[] args) {
        String name = "tanmay";
        int ACounter = 0;

        for(int i = 0 ; i < name.length(); i++) {
             if (name.charAt(i) == 'a') {
            ACounter++;
            
           }
            System.out.println(name.charAt(i));
         
        }
         System.out.println(ACounter);
    }
}