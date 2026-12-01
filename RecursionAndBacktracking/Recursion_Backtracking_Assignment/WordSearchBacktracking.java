import java.util.*;
public class WordSearchBacktracking {
    static final int[][] DIR={{-1,-1},{-1,0},{-1,1},{0,-1},{0,1},{1,-1},{1,0},{1,1}};
    static boolean exists(char[][] g,String w) {
        boolean[][] seen=new boolean[g.length][g[0].length];
        for(int r=0;r<g.length;r++)for(int c=0;c<g[0].length;c++)
            if(g[r][c]==w.charAt(0)&&search(g,w,0,r,c,seen))return true;
        return false;
    }
    static boolean search(char[][] g,String w,int i,int r,int c,boolean[][] seen) {
        if(i==w.length())return true;
        if(r<0||r>=g.length||c<0||c>=g[0].length||seen[r][c]||g[r][c]!=w.charAt(i))return false;
        seen[r][c]=true;
        for(int[] d:DIR)if(search(g,w,i+1,r+d[0],c+d[1],seen)){seen[r][c]=false;return true;}
        seen[r][c]=false; // undo choice
        return false;
    }
    static List<List<String>> allPaths(char[][] g,String w) {
        List<List<String>> ans=new ArrayList<>(); boolean[][] seen=new boolean[g.length][g[0].length];
        for(int r=0;r<g.length;r++)for(int c=0;c<g[0].length;c++)
            collect(g,w,0,r,c,seen,new ArrayList<>(),ans);
        return ans;
    }
    static void collect(char[][] g,String w,int i,int r,int c,boolean[][] seen,List<String> path,List<List<String>> ans) {
        if(r<0||r>=g.length||c<0||c>=g[0].length||seen[r][c]||g[r][c]!=w.charAt(i))return;
        seen[r][c]=true; path.add("("+r+","+c+")");
        if(i==w.length()-1)ans.add(new ArrayList<>(path));
        else for(int[] d:DIR)collect(g,w,i+1,r+d[0],c+d[1],seen,path,ans);
        path.remove(path.size()-1); seen[r][c]=false;
    }
    public static void main(String[] args) {
        char[][] g={{'C','A','T','S'},{'O','R','E','A'},{'D','E','A','M'},{'E','L','L','S'}};
        System.out.println("DREAM exists: "+exists(g,"DREAM"));
        System.out.println("All paths: "+allPaths(g,"DREAM"));
    }
}
