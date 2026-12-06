package LinkedListBasics;



public class LinkedListBasics {

    public static void main(String[] args) {
    
        // ‼️ BASICS OF MAKING THE LL AND ADDING THE DATA ,NODE,INIT, TRAVERSING!
        // class Node {
        //     int data;
        //     Node next;

        //     Node (int data) {
        //         this.data = data;
        //         this.next = null;
        //     }
        // }

        // Node first = new Node(10);
        // Node second = new Node(20);
        // Node third = new Node(30);

        // first.next = second;
        // second.next = third;

        // Node current = first;

        // while (current != null) {
        //     System.out.println(current.data);
        //     current = current.next;
        // }


        // ‼️ inserting new node at beginning 

        // class Node {
        //     int data;
        //     Node next;

        //     Node (int data) {
        //         this.data = data;
        //         this.next = null;
        //     }
        // }

        // Node first = new Node(10);
        // Node second = new Node(20);
        // Node third = new Node(30);
        
        // first.next = second;
        // second.next = third;

        // Node newfirst = new Node(5);

        // newfirst.next = first;
        // first = newfirst;
        // Node current = first;

        // while (current != null) {
        //     System.out.println(current.data);
        //     current = current.next;
        // }

    //‼️ inserting new end node 
//     class Node {
//         int data;
//         Node next;

//         Node (int data) {
//             this.data = data;
//             this.next = null;
//         }
//     }
//     Node first = new Node(10);
//     Node second = new Node(20);
//     Node third = new Node(30);

//     first.next = second;
//     second.next = third;

//     Node last = new Node(40);

//      Node current = first;

//      while (current.next != null) {
//             current = current.next;
//        }
//         current.next = last;
//         current = first;

//     while (current != null) {
//         System.out.println(current.data);
//     current = current.next;
// }

// ‼️ deletion of first node 

        // class Node {
        //     int data;
        //     Node next;

        //     Node (int data) {
        //         this.data = data;
        //         this.next = null;
        //     }
        // }

        // Node first = new Node(1);
        // Node second = new Node(2);
        // Node third = new Node(3);
        
        // first.next = second;
        // second.next = third;

        // first = second;

        // Node current = first;

        // while (current != null) {
        //     System.out.println(current.data);
        //     current = current.next;
        // }

        //‼️ deletion of last node

        // class Node {
        //     int data; 
        //     Node next;

        //     Node  (int data) {
        //         this.data = data;
        //         this.next = null;
        //     }
        // }

        // Node first = new Node(1);
        // Node second = new Node(2);
        // Node third = new Node(3);

        // first.next = second;
        // second.next = third;

        // Node current = first;

        // while( current.next.next != null) {
        //     current = current.next;
        // }
        // current.next = null;

        // current = first;

        // while (current != null) {
        //    System.out.println(current.data);
        //     current = current.next;
            
        // }

        // ‼️ DELETING MIDDLE NODE
        // class node {
        //     int data;
        //     node next;

        //      node (int data) {
        //     this.data = data;
        //     this.next = null;
        //      }
        // }

        // node first = new node(1);
        // node second = new node(2);
        // node third = new node(3);
        // node fourth = new node(4);
        // node fifth = new node(5);

        // first.next = second;
        // second.next = third;
        // third.next = fourth;
        // fourth.next = fifth;
       
        // node current = first;
       
        // while ( current.next != third) {
        //     current = current.next;
        // }
        // current.next = current.next.next;

        // current = first;
        // while (current != null ) {
        //     System.out.println(current.data);
        //     current = current.next;
        // }

        // ‼️ REVERSING THE LL
    //     class node {
    //         int data;
    //         node next;

    //         node(int data) {
    //             this.data = data;
    //             this.next = null;
    //         }
    //     }
    //     node first = new node(1);
    //     node second = new node(2);
    //     node third = new node(3);
    //     node fourth = new node(4);

    //     first.next = second;
    //     second.next = third;
    //     third.next = fourth;

    //     node current = first;
    //     node prev = null;
    //     node next;

    // while (current !=  null) {
    //    next = current.next;
    //    current.next = prev;
    //    prev = current;
    //    current = next;
       
    //     }
    //     current = prev;
    // while (current != null) {
    //         System.out.println(current.data);
    //         current = current.next;
    //     }

    // ⚠️ inserting in between

    // class node {
    //     int data;
    //     node next;

    //     node (int data) {
    //         this.data = data;
    //         this.next = null;
    //     }
    // }

    // node first = new node(10);
    // node second = new node(20);
    // node third = new node(30);
    // node fourth = new node(40);

    // first.next = second;
    // second.next = third;
    // third.next = fourth;

    // node insert1 = new node(25);
        
    // insert1.next = third;
    // third = insert1;
    // second.next = insert1;
    
    // node current = first;

    // while (current != null) {
    //     System.out.println(current.data);
    //     current = current.next;
    // }

    //‼️ LC 876
    class node {
    int data;
    node next;
        
    node ( int data) {
        this.data = data;
        this.next = null;
        }
    }

    node first = new node(10);
    node second = new node(20);
    node third = new node(30);
    node fourth = new node(40);
    node fifth = new node(50);

    first.next = second;
    second.next = third;
    third.next = fourth;
    fourth.next = fifth;

    node slow = first;
    node fast = first;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    node current = slow;
    while (current != null) {
        System.out.println(current.data);
        current = current.next;
    }
 

    } 
}