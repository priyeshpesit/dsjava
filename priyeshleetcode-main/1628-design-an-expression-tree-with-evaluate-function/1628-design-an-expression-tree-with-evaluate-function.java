abstract class Node { public abstract int evaluate();};

class TreeNode extends Node {
    String[] postfix;
    TreeNode(String[] arr) {this.postfix = arr;}
     
    public int evaluate(){
        Stack<Integer> stack = new Stack<>();
        for (String str : postfix) {
            char ch = str.charAt(0);
            if (ch=='+' || ch=='-' || ch=='*' || ch=='/') {
                int a = stack.pop();
                int b = stack.pop();
                int c = ch=='+' ? b+a : ch=='-' ? b-a : ch=='*' ? b*a : b/a;
                stack.push(c);
            }else stack.push(Integer.valueOf(str));
        }
        return stack.pop();
    }       
}

class TreeBuilder{
    Node buildTree(String[] postfix) {
        return new TreeNode(postfix);
    }
};



/**
 * Your TreeBuilder object will be instantiated and called as such:
 * TreeBuilder obj = new TreeBuilder();
 * Node expTree = obj.buildTree(postfix);
 * int ans = expTree.evaluate();
 */