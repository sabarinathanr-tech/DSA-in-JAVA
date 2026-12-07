package BackTracking;
import java.util.*;
public class Maze {

    // find total no path to reach 1,1
    // constraint go down or right
     
    static int count(int r,int c){
        if(r==1 || c==1){
            return 1;
        }
        int left=count(r-1,c);
        int right=count(r,c-1);

        return left+right;
    }

    static  void path(String p,int r,int c){
        if(r==1 && c==1){
            System.out.println(p);
            return;
        }

        if(r>1){
            path(p+'D',r-1,c);
        }
        if(c>1){
            path(p+'R',r,c-1);
        }


    }

    // return in arrayList

    static  ArrayList<String> pathRet(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();

        if(r>1){
            list.addAll(pathRet(p+'D',r-1,c));
        }
        if(c>1){
            list.addAll(pathRet(p+'R',r,c-1));
        }

        return list;

    }


    // diagonal
    static  ArrayList<String> pathRetD(String p,int r,int c){
        if(r==1 && c==1){
            ArrayList<String> list=new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> list=new ArrayList<>();

        if(r>1 && c>1){
            list.addAll(pathRetD(p+'D',r-1,c-1));
        }

        if(r>1){
            list.addAll(pathRetD(p+'V',r-1,c));
        }
        if(c>1){
            list.addAll(pathRetD(p+'H',r,c-1));
        }

        return list;

    }


    // Maze with obstacles

    static void mazeObstacles(String p,boolean[][] board,int r,int c){
        if(r==board.length-1 && c==board[0].length-1){
            System.out.println(p);
            return;
        }

        if(!board[r][c]){
            return;
        }

        if(r<board.length-1){
            mazeObstacles(p+"D", board, r+1, c);
        }
        if(c<board[0].length-1){
            mazeObstacles(p+'R', board, r, c+1);
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println(count(3,3));
        System.out.println();
        path("",3,3);

        boolean[][] board={
            {true,true,true},
            {true,false,true},
            {true,true,true}
        };

        System.out.println(pathRet("",3,3));
        System.out.println();
        System.out.println(pathRetD("",3,3));
        System.out.println();

        mazeObstacles("",board,0,0);



    }
}
