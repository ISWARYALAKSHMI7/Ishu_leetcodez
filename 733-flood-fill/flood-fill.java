class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[image.length][image[0].length];
        int original = image[sr][sc];

        if(color == original){
            return image;
        }

        bfs(image, sr, sc, color, original, visited, q);

        return image;
        
    }

    public static void bfs(int[][] image, int r, int c, int color, int ori, boolean[][] visited, Queue<int[]> q){

        // if(r < 0 || c < 0 || r >= image.length || c >= image[0].length || image[r][c] != ori){
        //         return;
        // }

        visited[r][c] = true;
        q.offer(new int[]{r, c});
        image[r][c] = color;

        int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
        };

        while(!q.isEmpty()){

            int curr[] = q.poll();
            int vr = curr[0];
            int vc = curr[1];

        for(int[] direction: directions){
            int nr = vr + direction[0];
            int nc = vc + direction[1];

            if(nr < 0 || nc < 0 || nr >= image.length || nc >= image[0].length || image[nr][nc] != ori || visited[nr][nc])
            {
                continue;
            }

            image[nr][nc] = color;

            q.offer(new int[]{nr, nc});
            visited[nr][nc] = true;

        }
        }


    }
}