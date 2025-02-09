class AutocompleteSystem {
    private final int topK = 3;
    private final Trie root;
    private StringBuilder search;
    private Trie searchTrie;
    private final List<String> EMPTY = new ArrayList<>();
    private final static char whiteSpace = ' ';
    class Trie {
        public int time;
        public List<Trie> hots;
        public Trie[] nexts;
        public String sentence;
        public Trie parent;
        public Trie (Trie parent, String sentence, int time) {
            hots = new LinkedList<>();
            this.parent = parent;
            this.sentence = sentence;
            this.nexts = new Trie[27];
            this.time = time;
        }

    }
    private List<String> getHots(Trie trie) {
        List<String> list = new ArrayList<>();
        for(Trie c : trie.hots) {
            list.add(c.sentence);
        }
        return list;
    }
    
    private void insert(String sentence, int time) {
        Trie current = root;
        char[] arr = sentence.toCharArray();
        for (int i = 0; i < arr.length - 1; i++) {
            int nextChar = arr[i] == whiteSpace ? 26 : (arr[i] - 'a');
            if (current.nexts[nextChar] == null) {
                current.nexts[nextChar] = new Trie(current, null, 0);
            }
            current = current.nexts[nextChar];
        }
        int last = arr[arr.length - 1] == whiteSpace ? 26 : (arr[arr.length - 1] - 'a');
        if (current.nexts[last] != null) {
            current.nexts[last].time += time;
            current.nexts[last].sentence = sentence;
        } else {
            current.nexts[last] = new Trie(current, sentence, time);
        }
        current = current.nexts[last];
        updateHots(current);
    }
    
    private void updateHots(Trie current) {
        Trie toComp = current;
        String sentence = current.sentence;
        int time = current.time;
        while (current != null) {            
            List<Trie> hots = current.hots;
            if (!hots.contains(toComp)) {
                hots.add(toComp);
            }
            Collections.sort(hots, (a, b) -> b.time == a.time ? a.sentence.compareTo(b.sentence) : b.time - a.time);
            if (hots.size() > topK) {
                hots.remove(topK);
            }
            current = current.parent;
        }
    }

    public AutocompleteSystem(String[] sentences, int[] times) {
        root = new Trie(null, null, 0);
        int n = times.length;
        for (int i = 0; i < n; i++) {
            insert(sentences[i], times[i]);
        }
   
    }

    public List<String> input(char c) {
        if (search == null) {
            search = new StringBuilder();
            searchTrie = root;
        }       
        if (c == '#') {
            String sentence = search.toString();
            insert(sentence, 1);
            search = null;            
            return EMPTY;
        } else {
            search.append(c);
            int next = c == whiteSpace ? 26 : (c - 'a');
            if (searchTrie == null || searchTrie.nexts[next] == null) {
                searchTrie = null;
                return EMPTY;
            }
            searchTrie = searchTrie.nexts[next];
            return getHots(searchTrie);
        }        
    }
}

/**
 * Your AutocompleteSystem object will be instantiated and called as such:
 * AutocompleteSystem obj = new AutocompleteSystem(sentences, times);
 * List<String> param_1 = obj.input(c);
 */