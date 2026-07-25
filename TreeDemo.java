class TreeNode {

    int data;
    TreeNode left;
    TreeNode right;

    TreeNode(int data) {
        this.data = data;
    }
}

public class TreeDemo {

    public static void main(String[] args) {

        TreeNode root = new TreeNode(10);

        TreeNode node20 = new TreeNode(20);
        TreeNode node30 = new TreeNode(30);
        TreeNode node40 = new TreeNode(40);
        TreeNode node50 = new TreeNode(50);

        root.left = node20;
        root.right = node30;

        node20.left = node40;
        node20.right = node50;
    }
}
 
