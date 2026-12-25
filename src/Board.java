package src;

import java.util.Random;


public class Board {

    private final int ROWS;
    private final int COLS;
    private final int MINE_COUNT;

    private Cell[][] grid;

    public Board(int ROWS,int COLS,int MINE_COUNT){

        this.ROWS=ROWS;
        this.COLS=COLS;
        this.MINE_COUNT=MINE_COUNT;

        grid = new Cell[ROWS][COLS];

        for(int r=0;r<ROWS;r++){
            for(int c=0; c<COLS;c++){

                grid [r][c]=new Cell();
            }
        }

        placeMine();
        calculateAdjacentMines();
        
    }

    private void placeMine(){
        Random rand = new Random();
        int placed=0;

        while(placed<MINE_COUNT){
            int r=rand.nextInt(ROWS);
            int c=rand.nextInt(COLS);

            if(!grid[r][c].isMine())
            {
                grid[r][c].setMine(true);
                placed++;

            }
        }
    }

    private void calculateAdjacentMines(){

        for(int r=0;r<ROWS;r++)
        {
            for(int c=0;c<COLS;c++)
                
            {

                int count=0;
                for(int dr=-1;dr<=1;dr++)
                {
                    for(int dc=-1;dc<=1;dc++)
                    {
                        if(dc==0 && dr==0){
                            continue;
                        }

                        int nr=r+dr;
                        int nc=c+dc;

                        if(nr>=0 && nr<ROWS && nc>=0 && nc<COLS){

                            if(grid[nr][nc].isMine())
                            {
                                count++;
                            }
                        }
                    }
                }

                grid[r][c].setAdjacentMines(count);
            }

            
        }

    }

    public void display(boolean showMines){
        for(int r=0;r<=ROWS;r++){
            for(int c=0;c<=COLS;c++){
                if(r==0 && c==0){System.out.print("    ");}

                else if(r==0){
                    System.out.print(c+"    ");
                }

                else if(c==0){
                    System.out.print((char)('A'+(r-1))+"    ");
                }

                else
                { 
                    
                if(showMines && grid[r-1][c-1].isMine())
                {
                    System.out.print("*    ");
                }

                else if(grid[r-1][c-1].isFlagged())
                {
                    System.out.print("F    ");
                }

                else if(grid[r-1][c-1].isRevealed())
                {
                    System.out.print(grid[r-1][c-1].getadjacentMines()+"    ");
                }

                else{
                    System.out.print("#    ");
                }

            }

            }

            System.out.println();
            System.out.println();
        }
    }

    public void toggleFlag(int r, int c){

        if(grid[r][c].isRevealed()){
            System.out.println("Can't flagged already revealed square!");
            return;
        }

        
            
            grid[r][c].setFlagged(!grid[r][c].isFlagged());
        
    }

    public boolean isFlagged(int r, int c) {
    return grid[r][c].isFlagged();
    }

    public boolean uncover(int r, int c){

        if(grid[r][c].isRevealed() || grid[r][c].isFlagged()){
            return true;
        }

        grid[r][c].setRevealed(true);

        if(grid[r][c].isMine()){

            return false;
        }

        if(grid[r][c].getadjacentMines()==0){
                for(int dr=-1;dr<=1;dr++)
                {
                    for(int dc=-1;dc<=1;dc++)
                    {
                        if(dc==0 && dr==0){
                            continue;
                        }

                        int nr=r+dr;
                        int nc=c+dc;

                        if(nr>=0 && nr<ROWS && nc>=0 && nc<COLS){
                            uncover(nr, nc);
                        }

                    }


        }

        }

        return true;
    }


    public boolean checkWin(){
        int count=0;
        for(int r=0;r<ROWS;r++){
            for(int c=0;c<COLS;c++){
                Cell cell=grid[r][c];

                if(!cell.isRevealed()){
                    count++;
                }
            }

            
        }
        return count==MINE_COUNT;
    }

    public boolean isRevealed(int r, int c){
        return grid[r][c].isRevealed();
    }

    public int getRow(){
        return ROWS;
    }

    public int getCol(){
        return COLS;
    }

    public int getMineCount(){
        return MINE_COUNT;
    }

    public boolean isMine(int r, int c) {
    return grid[r][c].isMine();
    }

    public int getAdjacentMines(int r, int c) {
    return grid[r][c].getadjacentMines();
    }

    



    
}
