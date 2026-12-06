package Arrays;

public class p2 {

    public  static class treenode {
        int val;
     treenode left, right;
     treenode( int val ) {this.val = val;} 
    }

    static void preorder (treenode n){
        if ( n == null) return ;
        System.out.println(n.val + " ");
        preorder(n.left);
        preorder(n.right);
    }
    public static void main(String[] args) {
    treenode root = new treenode(1);
    root.left = new treenode(2);
    root.right = new treenode(3);
    root.right.left = new treenode(4);
    root.right.right = new treenode(5);

    System.out.println(); preorder(root); System.out.println();
    }
}