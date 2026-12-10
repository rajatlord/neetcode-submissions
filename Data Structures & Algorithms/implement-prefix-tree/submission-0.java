class Node{ 
        Node[] children = new Node[26]; 
        boolean eow = false;
    }

class PrefixTree {
    private Node root;
    public PrefixTree() {
        root = new Node();
    }

    public void insert(String word) {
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
        Node node = find(word);
        return node != null && node.eow;
    }

    public boolean startsWith(String prefix) {
         return find(prefix) != null;
    }

    private Node find(String s ){
        Node curr = root;
        for(int i = 0 ; i < s.length(); i++){
            int idx = s.charAt(i) - 'a';
            if (curr.children[idx] == null) return null;
            curr = curr.children[idx];
        }
        return curr;
    }
}
