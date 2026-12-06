package BinaryTree;
import java.util.*;

class treenode {
    int val;
    treenode left, right;
    treenode(int val) { this.val = val;}
}

public class queue {

    //⚠️ Basics of Queue. / level order
    // static void levelorder(treenode root) {
    //     Queue<treenode> q  = new ArrayDeque<>();
    //     q.add(root);

    //     while (!q.isEmpty()) {
    //     treenode current = q.poll();
    //     System.out.print(current.val + " ");

    //     if (current.left != null ) q.add(current.left);
    //     if (current.right != null) q.add(current.right);

    //     }
    //  }

    //⚠️ level order by level

    static void levelorderbyorder(treenode root) {
        Queue<treenode> q = new ArrayDeque<>();
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();

            for ( int i = 0 ; i < size ; i++) {
                treenode current = q.poll();
                System.out.print(current.val + " ");

                if (current.left != null) q.add(current.left);
                if (current.right != null) q.add(current.right);
            }
            System.out.println();
        }
    }


     // Don't touch below
     public static void main(String[] args) {
        treenode root = new treenode(1);
        root.left = new treenode(2);
        root.right = new treenode(3);
        root.left.left = new treenode(4);
        root.left.right = new treenode(5);

        System.out.print("level: ");
        // levelorder(root);
        levelorderbyorder(root);
        System.out.println();
     }
}
