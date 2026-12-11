class TrieNode{
    TrieNode[] children = new TrieNode[26];
    String word;
}
class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = new TrieNode();
        for(String w: words){
            TrieNode curr = root;
            for(char ch: w.toCharArray()){
                int i = ch - 'a';
                if(curr.children[i] == null) curr.children[i] = new TrieNode();
                curr = curr.children[i];
            }
            curr.word = w;
        }

        List<String> result = new ArrayList<>();
        for(int r = 0; r < board.length; r++){
            for(int c = 0; c < board[0].length; c++){
                dfs(board, r, c, root, result);
            }
        } 
        return result;
    }

    private static final int[][] DIRS = {{-1,0}, {1,0}, {0,-1}, {0,1}};

    private void dfs(char[][] board, int r, int c, TrieNode node,List<String> result){
        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length) return;

        char ch = board[r][c];
        if(ch == '#' || node.children[ch - 'a'] == null) return; 

        TrieNode next = node.children[ch - 'a'];
        if(next.word != null){
            result.add(next.word);
            next.word = null;
        }

        board[r][c] = '#';
        for(int[] d : DIRS ) dfs(board, r + d[0], c + d[1], next, result);
        board[r][c] = ch;
    }
}
