public class BinarySearchTree extends BinaryTree {
    public void insert(int value) {
        root = insert(root, value);
    }

    private TreeNode insert(TreeNode n, int value) {
        if (n == null) return new TreeNode(value);
        if (value < n.data) n.left = insert(n.left, value);
        else if (value > n.data) n.right = insert(n.right, value);
        return n;
    }

    public boolean search(int value) {
        TreeNode cur = root;
        while (cur != null) {
            if (value == cur.data) return true;
            cur = (value < cur.data) ? cur.left : cur.right;
        }
        return false;
    }

    public int min() {
        if (root == null) throw new IllegalStateException("Tree kosong");
        TreeNode cur = root;
        while (cur.left != null) cur = cur.left;
        return cur.data;
    }

    public int max() {
        if (root == null) throw new IllegalStateException("Tree kosong");
        TreeNode cur = root;
        while (cur.right != null) cur = cur.right;
        return cur.data;
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    private TreeNode delete(TreeNode n, int value) {
        if (n == null) return null;
        if (value < n.data) {
            n.left = delete(n.left, value);
        } else if (value > n.data) {
            n.right = delete(n.right, value);
        } else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            TreeNode succ = n.right;
            while (succ.left != null) succ = succ.left;
            n.data = succ.data;
            n.right = delete(n.right, succ.data);
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println("\n=== BINARY SEARCH TREE ===");
        BinarySearchTree bst = new BinarySearchTree();
        for (int v : new int[]{50, 30, 70, 20, 40, 60, 80}) bst.insert(v);
        System.out.print("Inorder (terurut): "); bst.inorder();
        System.out.print("Level order      : "); bst.levelOrder();
        System.out.println("Cari 60? " + bst.search(60));
        System.out.println("Cari 99? " + bst.search(99));
        System.out.println("Min: " + bst.min() + ", Max: " + bst.max());
        bst.delete(50);
        System.out.print("Setelah hapus 50 : "); bst.inorder();
        System.out.println("Tinggi: " + bst.height() + ", jumlah node: " + bst.count());
    }
}