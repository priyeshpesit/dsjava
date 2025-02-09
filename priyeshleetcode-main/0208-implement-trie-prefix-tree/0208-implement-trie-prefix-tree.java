class Trie {
    
    public TrieNode root;
    
    
    class TrieNode {
        
       
        Map<Character , TrieNode> children;
        boolean isWord;
        
        public TrieNode() {
            children = new HashMap<>();
            isWord= false;
        }
        
    }
    
    public Trie() {
            
            root = new TrieNode();
        }
        
        
    
    
    public void insert(String word) {
        
        TrieNode curr = this.root;
        
        for(char ch: word.toCharArray()){
            
            curr.children.putIfAbsent(ch , new TrieNode());
            curr = curr.children.get(ch);
        }
        
        curr.isWord= true;
        
    }
    
    public boolean search(String word) {
       TrieNode current = root;
       for (char ch : word.toCharArray()) {
            current = current.children.get(ch);
            if (current == null) {
                return false;
            }
        }
        return current!= null && current.isWord;
    }
        
    public boolean startsWith(String prefix) {
        
       TrieNode current = root;
       for (char ch : prefix.toCharArray()) {
            if(current!=null)
              current = current.children.get(ch);

        }
        return current!= null;
        
    }
}
    


/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */