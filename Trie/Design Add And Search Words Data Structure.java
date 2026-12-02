/*
    I used Trie to implement the Dictionary logic. For 'addWord' method, I used the regular Trie word insertion approach. For 'search' method,
    becuase it can contain dots, which signify any letter, I used depth-first-search approach to iterate over possible branches.

    L = length of the word, K = number of nodes in the Trie

    Time Complexity:
        addWord: O(L)
        search:  O(L) without dots, O(K) worst case with dots

    Space Complexity:
        Trie storage: O(K)
        addWord: O(L) for new nodes
        search:  O(L) for the recursion stack
*/

class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        this.isEndOfWord = false;
    }
}

class WordDictionary {
    private final TrieNode root = new TrieNode();

    public WordDictionary() {

    }

    public void addWord(String word) {
        TrieNode temp = root;

        for (char letter : word.toCharArray()) {
            int index = letter - 'a';
            if (temp.children[index] == null) {
                temp.children[index] = new TrieNode();
            }

            temp = temp.children[index];
        }

        temp.isEndOfWord = true;
    }

    public boolean search(String word) {
        return find(word, 0, root);
    }

    private boolean find(String prefix, int index, TrieNode node) {
        if (node == null) return false;
        if (index == prefix.length()) return node.isEndOfWord;

        char symbol = prefix.toCharArray()[index];

        if (symbol != '.') return find(prefix, index + 1, node.children[symbol - 'a']);

        for (TrieNode temp : node.children) {
            if (find(prefix, index + 1, temp)) return true;
        }

        return false;
    }
}