class Node{
    Node[] children = new Node[26];
    boolean eow = false;
}
class WordDictionary {
    private Node root;
    public WordDictionary() {
        root = new Node();
    }

    public void addWord(String word) {
        Node curr = root;
        for(int i = 0; i < word.length(); i++){
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int i , Node node){
        if(i == word.length()){
            return node.eow;
        }

        char c = word.charAt(i);

        if(c == '.'){
            for(Node child: node.children){
                if(child != null && dfs(word, i+1, child)){
                    return true;
                }
            }
            return false;
        }

        Node next = node.children[c-'a'];
        if(next == null) return false;
        return dfs(word, i+1, next);
    }
}
