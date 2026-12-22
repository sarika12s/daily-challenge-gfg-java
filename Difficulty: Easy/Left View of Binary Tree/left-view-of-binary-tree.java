/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/
class Solution {
    ArrayList<Integer> leftView(Node root) {
        ArrayList<Integer> result = new ArrayList<>();

        solve(root, result, 0);

        return result;
    }

    void solve(Node curr, ArrayList<Integer> result, int currDepth) {
        if (curr == null) {
            return;
        }

        if (currDepth == result.size()) {
            result.add(curr.data);
        }

        solve(curr.left, result, currDepth + 1);
        solve(curr.right, result, currDepth + 1);
    }
}