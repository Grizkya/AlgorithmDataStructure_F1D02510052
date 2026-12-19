public class BinaryTree {
    protected TreeNode root;

    public BinaryTree() { }

    public BinaryTree(TreeNode root) { 
        this.root = root; 
    }

    public boolean isEmpty() { 
        return root == null; 
    }

    public void inorder() { 
        inorder(root);   
        System.out.println(); 
    }
    public void preorder() { 
        preorder(root);  
        System.out.println(); 
    }
    public void postorder() { 
        postorder(root); 
        System.out.println(); 
    }

    // left -> root -> right
    private void inorder(TreeNode n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.data + " ");
        inorder(n.right);
    }

    // root -> left -> right
    private void preorder(TreeNode n) {
        if (n == null) return;
        System.out.print(n.data + " ");
        preorder(n.left);
        preorder(n.right);
    }

    // left -> right -> root
    private void postorder(TreeNode n) {
        if (n == null) return;
        postorder(n.left);
        postorder(n.right);
        System.out.print(n.data + " ");
    }

    // ngecek per level, dari kiri ke kanan
    public void levelOrder() {
        if (root == null) { System.out.println(); return; }
        TreeNode[] queue = new TreeNode[count()];
        int front = 0, rear = 0;
        queue[rear++] = root;
        while (front < rear) {
            TreeNode n = queue[front++];
            System.out.print(n.data + " ");
            if (n.left != null) queue[rear++] = n.left;
            if (n.right != null) queue[rear++] = n.right;
        }
        System.out.println();
    }

    public int height() { return height(root); }

    private int height(TreeNode n) {
        if (n == null) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    public int count() { return count(root); }

    private int count(TreeNode n) {
        if (n == null) return 0;
        return 1 + count(n.left) + count(n.right);
    }

    public static void main(String[] args) {
        System.out.println("=== BINARY TREE ===");
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        BinaryTree bt = new BinaryTree(root);
        System.out.print("Preorder   : "); bt.preorder();
        System.out.print("Inorder    : "); bt.inorder();
        System.out.print("Postorder  : "); bt.postorder();
        System.out.print("Level order: "); bt.levelOrder();
        System.out.println("Tinggi: " + bt.height() + ", jumlah node: " + bt.count());
    }
}