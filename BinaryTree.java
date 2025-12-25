public class BinaryTree {
    private BTNode root;

    public BinaryTree() {
        root = null;
    }

    // ================= PREORDER =================
    // Root --> Left --> Right
    private void PreOrder(BTNode root) {
        if (root == null) {
            return;
        }
        System.out.println(root.data);

        if (root.left != null) {
            PreOrder(root.left);
        }
        if (root.right != null) {
            PreOrder(root.right);
        }
    }

    public void PreOrder() {
        PreOrder(root);
    }

    // ================= POSTORDER =================
    // Left --> Right --> Root
    private void PostOrder(BTNode root) {
        if (root == null) {
            return;
        }

        if (root.left != null) {
            PostOrder(root.left);
        }
        if (root.right != null) {
            PostOrder(root.right);
        }

        System.out.println(root.data);
    }

    public void PostOrder() {
        PostOrder(root);
    }

    // ================= INORDER =================
    // Left --> Root --> Right
    private void Inorder(BTNode root){
        if(root==null){
            return;
        }

        if(root.left!=null){
            Inorder(root.left);
        }

        System.out.println(root.data);

        if(root.right!=null){
            Inorder(root.right);
        }
    }
    public void Inorder(){
        Inorder(root);
    }

    public void insert(int data){
        if(root==null){
            root=new BTNode(data);
        }
    }
}
