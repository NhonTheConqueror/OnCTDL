package Tree;

import java.util.ArrayList;


public class BinarySearchTree extends Tree{
    private Node root;

    private  ArrayList<Integer> InOrderList, PreOrderList, PostOrderList;

    public BinarySearchTree(Node root) {
        this.root = root;
    }

    // --- INSERTION ---
    public void insert(int value) {root = insert(root, value);}

    private Node insert(Node current, int num) {
        if (current == null) {
            return new Node(num);
        }
        if (num < current.data) {
            current.leftBranch = insert(current.leftBranch, num);
        } else if (num > current.data) {
            current.rightBranch = insert(current.rightBranch, num);
        }

        return current;
    }

    // --- DELETION ---
    public void delete(int value) {root = delete(root, value);}

    private Node delete(Node current, int num) {
        if (current == null) {return null;} // Node not found

        if (num < current.data) current.leftBranch = delete(current.leftBranch,num);
        else if (num > current.data) current.rightBranch = delete(current.rightBranch,num);
        else {
            // Found node to delete
            // Case 1 & 2: Leaf node or node with 1 child
            if (current.leftBranch==null) {return current.rightBranch;}
            else if (current.rightBranch==null) {return current.leftBranch;}

            // Case 3: Node with 2 children
            // Replace with minimum value from right subtree (in-order successor)
            // min value is the end of left branch
            current.data = findMin(current.rightBranch);
            // Delete the successor node from the right subtree
            current.rightBranch = delete(current.rightBranch, current.data);
        }

        return current;
    }

    private int findMin(Node node) {
        int minVal = node.data;
        while (node.leftBranch != null) {
            minVal = node.leftBranch.data;
            node = node.leftBranch;
        }   return minVal;
    }

    // --- TRAVERSAL ---

    //In-order: Left - Node - Right
    public ArrayList<Integer> getInOrder(){
        InOrderList = new ArrayList<>();
        inOrder(this.root);
        return InOrderList;
    }//Application: get the list which sort ASC
    private void inOrder(Node current){
        if(current==null){return;}   
        if(current.leftBranch != null) {inOrder(current.leftBranch);}
        InOrderList.add(current.data);
        if(current.rightBranch != null){inOrder(current.rightBranch);}
    }

    //Pre-Order: Node - Left - Right
    public ArrayList<Integer> getPreOrder(){
        PreOrderList = new ArrayList<>();
        preOrder(this.root);
        return PreOrderList;
    }//Application: if u insert PreOrderList in a new Tree, it will be the copy of this list
    private void preOrder(Node current){
        if(current==null){return;}   
        PreOrderList.add(current.data);
        if(current.leftBranch != null) {preOrder(current.leftBranch);}
        if(current.rightBranch != null){preOrder(current.rightBranch);}
    }

    //Post-Order: Left - Right - Node
    public ArrayList<Integer> getPostOrder(){
        PostOrderList = new ArrayList<>();
        postOrder(this.root);
        return PostOrderList;
    }//Application: idk shit
    private void postOrder(Node current){
        if(current==null){return;}   
        if(current.leftBranch != null) {postOrder(current.leftBranch);}
        if(current.rightBranch != null){postOrder(current.rightBranch);}
        PostOrderList.add(current.data);
    }

    // --- Other ---

    public int getSize(){
        if(this.root != null)  return size(this.root.leftBranch) + size(this.root.rightBranch) + 1;
        return 0;
    }
    private int size(Node current){
        if(current != null) return size(current.leftBranch) + size(current.rightBranch) + 1;
        return 0;
    }

    public int getHeight(){
        if(this.root != null) return height(this.root,1);
        return 0;
    }
    private int height(Node current, int max) {
        if(current==null) return max;

        int rights = height(current.rightBranch,(current.rightBranch!=null)?max+1:0);
        int lefts = height(current.leftBranch,(current.leftBranch!=null)?max+1:0);

        return Math.max(rights, lefts);
    }

    public int getDepth(Node that){
        if(this.root != null) return depth(this.root, that);
        return -1;
    } // root in coordinates 0
    private int depth(Node thisNode, Node thatNode){
        int ans = 0;
        while(thisNode.data != thatNode.data){
            if(thatNode.data > thisNode.data){
                if(thisNode.rightBranch!=null) thisNode = thisNode.rightBranch;
                else return -1;
            }
            else if(thatNode.data < thisNode.data){
                if(thisNode.leftBranch!=null) thisNode = thisNode.leftBranch;
                else return -1;
            }
            ans+=1;
        }
        return ans;
    }

}