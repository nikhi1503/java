class node{
    int data;
    node left;
    node right;

    public node(int key){
        data=key;
        left=null;
        right=null;
    }
}
public class p1_representaion{
    public static void main(String[] args){
        node root=new node(1);
        root.left=new node(2);
        root.right=new node(3);
        root.right.left=new node(3);
    }
}

