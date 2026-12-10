class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        boolean[][] visited = new boolean[image.length][image[0].length];
        int original = image[sr][sc];
        dfs(image, sr, sc, color, visited, original);
        return image;
        
    }

    public static void dfs(int[][] image, int r, int c, int color, boolean[][] visited, int ori){

        if(r < 0 || c < 0 || r >= image.length || c >= image[0].length || image[r][c] != ori || visited[r][c]){
                return;
        }

        image[r][c] = color;

        visited[r][c] = true;

        int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
        };

        for(int[] direction: directions){
            int nr = r + direction[0];
            int nc = c + direction[1];

            dfs(image, nr, nc, color, visited, ori);

        }


    }
}