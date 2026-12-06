package BinaryTree;
import java.util.*;

class TreeNode {
    int val;
    TreeNode left , right;
    TreeNode ( int val) { this.val = val ;}
}

public class basics { 
    static int countNodes(TreeNode n) {
        if ( n == null ) return 0;
        return 1 + countNodes(n.left) + countNodes(n.right);
    }

    static int height(TreeNode n) {
        if ( n == null ) return 0;
        int leftheight = height(n.left);
        int rightheight = height(n.right);
        return 1 + Math.max(leftheight, rightheight);
    }

    static void preorder(TreeNode n ){
        if ( n == null ) return ;
        System.out.print(n.val + " ");
        preorder(n.left);
        preorder(n.right);
    }

    static void inorder(TreeNode n) {
        if ( n == null ) return;
        inorder(n.left);
        System.out.print(n.val + " ");
        inorder(n.right);
    }

    static void postorder(TreeNode n) {
        if ( n == null ) return ;
        postorder(n.left);
        postorder(n.right);
        System.out.print(n.val + " ");
    }
    public static void main(String[] args) {
        TreeNode root  = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println("pre: "); preorder(root); System.out.println();
        System.out.println("ino: "); inorder(root); System.out.println();
        System.out.println("pos: "); postorder(root); System.out.println();
        System.out.println("count: " + countNodes(root)); 
        System.out.println("Height: " + height(root));
    }
}
