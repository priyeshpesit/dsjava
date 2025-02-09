class WordDictionary {
    
    TrieNode root;

    /** Initialize your data structure here. */
    public WordDictionary() {
        this.root = new TrieNode();
    }
    
    /** Adds a word into the data structure. */
    public void addWord(String word) {
        TrieNode node = root;
        for(char ch : word.toCharArray()){
            if (node.child[ch - 'a'] == null){
                node.child[ch - 'a'] = new TrieNode();
            }
            node = node.child[ch - 'a'];
        }
        node.isWord = true;
    }
    
    /** Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter. */
    public boolean search(String word) {
        return search(word, this.root, 0);
    }
    
    private boolean search(String word, TrieNode node, int index){
             
        if (index == word.length()) return node.isWord;
        
        if(word.charAt(index) != '.'){
            return (node.child[word.charAt(index) - 'a'] != null  && 
                   search(word, node.child[word.charAt(index) - 'a'], index+1));
        }else{
            for(TrieNode n : node.child){
                if (n != null && search (word, n, index+1)) return true; 
            }
            return false;
        }
        
    }
}

class TrieNode{
    
    TrieNode[] child;
    boolean isWord;
    
    TrieNode(){
        this.child = new TrieNode[26];
        this.isWord = false;
    }
}


// class TrieNode {
//     Map<Character, TrieNode> children = new HashMap();
//     boolean word = false;
//     public TrieNode() {}
// }

// class WordDictionary {
//     TrieNode trie;

//     /** Initialize your data structure here. */
//     public WordDictionary() {
//         trie = new TrieNode();
//     }

//     /** Adds a word into the data structure. */
//     public void addWord(String word) {
//         TrieNode node = trie;

//         for (char ch : word.toCharArray()) {
//             if (!node.children.containsKey(ch)) {
//                 node.children.put(ch, new TrieNode());
//             }
//             node = node.children.get(ch);
//         }
//         node.word = true;
//     }

//     /** Returns if the word is in the node. */
//     public boolean searchInNode(String word, TrieNode node) {
//         for (int i = 0; i < word.length(); ++i) {
//             char ch = word.charAt(i);
//             if (!node.children.containsKey(ch)) {
//                 // if the current character is '.'
//                 // check all possible nodes at this level
//                 if (ch == '.') {
//                     for (char x : node.children.keySet()) {
//                         TrieNode child = node.children.get(x);
//                         if (searchInNode(word.substring(i + 1), child)) {
//                             return true;
//                         }
//                     }
//                 }
//                 // if no nodes lead to answer
//                 // or the current character != '.'
//                 return false;
//             } else {
//                 // if the character is found
//                 // go down to the next level in trie
//                 node = node.children.get(ch);
//             }
//         }
//         return node.word;
//     }

//     /** Returns if the word is in the data structure. A word could contain the dot character '.' to represent any one letter. */
//     public boolean search(String word) {
//         return searchInNode(word, trie);
//     }
// }

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */