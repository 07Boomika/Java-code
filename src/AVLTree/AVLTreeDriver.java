package AVLTree;
public class AVLTreeDriver {
    public static void main(String[] args) {
        AVLTree avl = new AVLTree();
        avl.insert(10);
        avl.insert(20);
        avl.insert(30);
        avl.insert(40);
        avl.insert(50);
        avl.insert(25);
        System.out.print("In-order traversal of the AVL tree: ");
        avl.inOrder();
    }
}
