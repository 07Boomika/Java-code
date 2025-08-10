package Tree;

class TreeNode {
    int data;
    TreeNode left, right;

    TreeNode(int data) {
        this.data = data;
        left = right = null;
    }
}

class CircularQueue {
    TreeNode[] arr;
    int capacity, front = 0, rear = -1, size = 0;

    CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new TreeNode[capacity];
    }

    boolean isEmpty() {
        return size == 0;
    }

    boolean isFull() {
        return size == capacity;
    }

    void enQueue(TreeNode ob) {
        if (isFull()) {
            System.out.println("Overflow");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = ob;
        size++;
    }

    TreeNode deQueque() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return null;
        }
        TreeNode ob = arr[front];
        front = (front + 1) % capacity;
        size--;
        return ob;
    }
}

public class BinaryTreee {
    TreeNode root = null;
    static final int NODE_COUNT = 100;

    public void insert(int data) {
        TreeNode newNode = new TreeNode(data);
        if (root == null) {
            root = newNode;
            return;
        }

        CircularQueue q = new CircularQueue(NODE_COUNT);
        q.enQueue(root);

        while (!q.isEmpty()) {
            TreeNode current = q.deQueque();

            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                q.enQueue(current.left);
            }

            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                q.enQueue(current.right);
            }
        }
    }

    public void inOrder(TreeNode root) {
        if (root != null) {
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }
    }

    public void inOrder() {
        System.out.print("In-order: ");
        inOrder(root);
        System.out.println();
    }

    public void preOrder(TreeNode root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }

    public void preOrder() {
        System.out.print("Pre-order: ");
        preOrder(root);
        System.out.println();
    }

    public void postOrder(TreeNode root) {
        if (root != null) {
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }
    }

    public void postOrder() {
        System.out.print("Post-order: ");
        postOrder(root);
        System.out.println();
    }
}