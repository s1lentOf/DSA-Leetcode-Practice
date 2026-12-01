/*
    For this problem I use the regular implementation of the Trie using arrays, because the 'prefix' and 'word' can contain lowercase English
    letters only. 

    Time Complexity: O(L), where L is the length of the 'word' or 'prefix'
    Space Complexity: O(L), for insert()
*/

class Trie {
    private final TrieNode root = new TrieNode();

    public Trie() {

    }

    public void insert(String word) {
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
        TrieNode temp = find(word);
        return temp != null && temp.isEndOfWord; 
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }
    
    private TrieNode find(String prefix) {
        TrieNode temp = root;

        for (char letter : prefix.toCharArray()) {
            int index = letter - 'a';

            if (temp.children[index] == null) {
                return null;
            }

            temp = temp.children[index];
        }
        
        return temp;
    }
}

class TrieNode {
    TrieNode[] children;
    boolean isEndOfWord;

    public TrieNode() {
        this.children = new TrieNode[26];
        this.isEndOfWord = false;
    }
}