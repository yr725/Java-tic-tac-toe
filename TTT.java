import java.util.Scanner;
class TTT
{
    public void main(String []args)
    {
        System.out.println("\n\t\tTIC TAC TOE!\n No AI has been used,took me 3 hours to make this.\n    First enter Row number, then Column number.\n");
        Scanner sc = new Scanner(System.in);
        char[][] t = new char[3][3];
        System.out.println("\t\t   1 2 3\n");
        for(int r = 0; r<3; r++)
        {
            for(int c = 0; c<3; c++)
            {
                t[r][c] = ' ';
            }
            if(r != 2){
                System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
                System.out.println("\t\t   -----");
            }else{
                System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
            }
        }
        int row = 0;
        int column = 0;

        gameLoop:
        while(true)
        {
            System.out.println("Player 1(X):");
            System.out.println("Row: ");
            row = sc.nextInt();
            System.out.println("Column: ");
            column = sc.nextInt();
            while(row>3||column>3||t[row-1][column-1]!=' ')
            {
                System.out.println("\nWRONG MOVE! CHOOSE AGAIN!");
                System.out.println("Row: ");
                row = sc.nextInt();
                System.out.println("Column: ");
                column = sc.nextInt();
            }
            t[row-1][column-1] = 'X';
            System.out.println("\t\t   1 2 3\n");
            for(int r = 0; r<3; r++)
            {
                if(r != 2){
                    System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
                    System.out.println("\t\t   -----");
                }else{
                    System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
                }
            }
            for(int rc = 0; rc<3; rc++)
            {
                if(t[rc][0]==t[rc][1]&&t[rc][1]==t[rc][2]&&t[rc][2]!=' '){
                    System.out.println("\n\t\tPLAYER 1 WINS!!!");
                    break gameLoop;
                } else if(t[0][rc]==t[1][rc]&&t[1][rc]==t[2][rc]&&t[2][rc]!=' '){
                    System.out.println("\n\t\tPLAYER 1 WINS!!!");
                    break gameLoop;
                } else if(t[0][0]==t[1][1]&&t[1][1]==t[2][2]&&t[2][2]!=' '){
                    System.out.println("\n\t\tPLAYER 1 WINS!!!");
                    break gameLoop;
                } else if(t[0][2]==t[1][1]&&t[1][1]==t[2][0]&&t[2][0]!=' '){
                    System.out.println("\n\t\tPLAYER 1 WINS!!!");
                    break gameLoop;
                }
            }
            int tie = 0;
            for(int r = 0; r<3; r++)
            {
                for(int c = 0; c<3; c++)
                {
                    if(t[r][c]!=' ')
                    {
                        tie++;
                    }
                }
            }
            if(tie==9)
            {
                System.out.println("\n\t\tGAME TIED!");
                break gameLoop;
            }

            System.out.println("Player 2(O):");
            System.out.println("Row: ");
            row = sc.nextInt();
            System.out.println("Column: ");
            column = sc.nextInt();
            while(row>3||column>3||t[row-1][column-1]!=' ')
            {
                System.out.println("\nWRONG MOVE! CHOOSE AGAIN!");
                System.out.println("Row: ");
                row = sc.nextInt();
                System.out.println("Column: ");
                column = sc.nextInt();
            }
            t[row-1][column-1] = 'O';
            System.out.println("\t\t   1 2 3\n");
            for(int r = 0; r<3; r++)
            {
                if(r != 2){
                    System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
                    System.out.println("\t\t   -----");
                }else{
                    System.out.println("\t\t"+(r+1)+"  "+t[r][0]+"|"+t[r][1]+"|"+t[r][2]);
                }
            }
            for(int rc = 0; rc<3; rc++)
            {
                if(t[rc][0]==t[rc][1]&&t[rc][1]==t[rc][2]&&t[rc][2]!=' '){
                    System.out.println("\n\t\tPLAYER 2 WINS!!!");
                    break gameLoop;
                } else if(t[0][rc]==t[1][rc]&&t[1][rc]==t[2][rc]&&t[2][rc]!=' '){
                    System.out.println("\n\t\tPLAYER 2 WINS!!!");
                    break gameLoop;
                } else if(t[0][0]==t[1][1]&&t[1][1]==t[2][2]&&t[2][2]!=' '){
                    System.out.println("\n\t\tPLAYER 2 WINS!!!");
                    break gameLoop;
                } else if(t[0][2]==t[1][1]&&t[1][1]==t[2][0]&&t[2][0]!=' '){
                    System.out.println("\n\t\tPLAYER 2 WINS!!!");
                    break gameLoop;
                }
            }
        }
    }
