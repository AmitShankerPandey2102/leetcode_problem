/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        if(head==null) return head;
        Node curr = head;
        while(curr!=null){
            if(curr.child==null) curr=curr.next;
            else{
                Node fwd = curr.next;
                Node c = flatten(curr.child);
                curr.child = null;
                curr.next = c;
                c.prev = curr;
                Node temp = c;
                while(temp.next!=null) temp=temp.next;
                temp.next=fwd;
                if(fwd!=null) fwd.prev=temp;
                curr = fwd;
            }
        }
        return head;
    }
}


// public Node flatten(Node head) {	Linked list ko flatten karne ke liye function bana rahe hain.
// if(head == null) return head;	Agar list empty hai toh wahi return kar do.
// Node curr = head;	Current node ko head se initialize karo.
// while(curr != null) {	Jab tak current node null nahi hota, loop chalao.
// if(curr.child == null)	Check karo ki current node ka child exist karta hai ya nahi.
// curr = curr.next;	Child nahi hai toh next node par move karo.
// else {	Agar child exist karta hai toh else block execute karo.
// Node fwd = curr.next;	Current node ka next node temporarily save karo.
// Node c = flatten(curr.child);	Recursion se child linked list ko flatten karo.
// curr.child = null;	Current node ka child pointer null kar do.
// curr.next = c;	Current node ko flattened child list se connect karo.
// c.prev = curr;	Child list ke first node ka previous pointer current node banao.
// Node temp = c;	Temporary pointer ko child list ke first node par rakho.
// while(temp.next != null)	Child list ke last node tak traverse karo.
// temp = temp.next;	Temporary pointer ko next node par move karo.
// temp.next = fwd;	Child list ke last node ko original next node se connect karo.
// if(fwd != null) fwd.prev = temp;	Original next node ka previous pointer update karo.
// curr = fwd;	Traversal ko original next node se continue karo.
// return head;	Flattened linked list ka head return karo.
