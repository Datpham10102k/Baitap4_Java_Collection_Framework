public class BinarySearchTree {
    Node root;

    BinarySearchTree() {
        root = null;
    }

    // Duyệt Preorder
    void preorder(Node node) {
        if (node == null) return;

        // B1: Truy cập gốc
        System.out.print(node.key + " ");

        // B2: Duyệt trái
        preorder(node.left);

        // B3: Duyệt phải
        preorder(node.right);
    }
}
