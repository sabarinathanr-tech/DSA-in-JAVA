
import java.util.*;

class longestCommonSubsequenceJava
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[] arr1 = new int[r];
        int[] arr2 = new int[c];

        for(int i = 0; i < r; i++)
            arr1[i] = sc.nextInt();

        for(int i = 0; i < c; i++)
            arr2[i] = sc.nextInt();

        int[][] grid = new int[r+1][c+1];


        for(int row = 1; row <= r; row++)
        {
            for(int col = 1; col <= c; col++)
            {
                if(arr1[row-1] == arr2[col-1])
                {
                    grid[row][col] = 1 + grid[row-1][col-1];
                }
                else
                {
                    grid[row][col] = Math.max(
                        grid[row-1][col],
                        grid[row][col-1]
                    );
                }
            }
        }

        Stack<Integer> st = new Stack<>();

        int row = r;
        int col = c;

        while(row > 0 && col > 0)
        {
            if(arr1[row-1] == arr2[col-1])
            {
                st.push(arr1[row-1]);

                row--;
                col--;
            }
            else if(grid[row-1][col] > grid[row][col-1])
            {
                row--;
            }
            else
            {
                col--;
            }
        }

        System.out.println(grid[r][c]);

        while(!st.isEmpty())
        {
            System.out.print(st.pop() + " ");
        }

        System.out.println();
    }
}
