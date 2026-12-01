import java.util.*;
public class NQueens {
    static int[] solveOne(int n,boolean[][] forbidden) {
        int[] board=new int[n]; Arrays.fill(board,-1);
        return place(0,n,forbidden,board,new boolean[n],new boolean[2*n-1],new boolean[2*n-1])?board:null;
    }
    static boolean place(int row,int n,boolean[][] blocked,int[] board,boolean[] col,boolean[] down,boolean[] up) {
        if(row==n)return true;
        for(int c=0;c<n;c++){
            int d1=row-c+n-1,d2=row+c;
            if((blocked!=null&&blocked[row][c])||col[c]||down[d1]||up[d2])continue;
            board[row]=c; col[c]=down[d1]=up[d2]=true;
            if(place(row+1,n,blocked,board,col,down,up))return true;
            board[row]=-1; col[c]=down[d1]=up[d2]=false;
        }
        return false;
    }
    static void print(int[] b) {
        if(b==null){System.out.println("No solution");return;}
        for(int r=0;r<b.length;r++){for(int c=0;c<b.length;c++)System.out.print(b[r]==c?"Q ":" .");System.out.println();}
        System.out.println("board[] = "+Arrays.toString(b));
    }
    public static void main(String[] args) {
        System.out.println("N=4 first solution:"); print(solveOne(4,null));
        boolean[][] blocked=new boolean[4][4]; blocked[0][1]=true;
        System.out.println("With square (0,1) forbidden:"); print(solveOne(4,blocked));
    }
}
