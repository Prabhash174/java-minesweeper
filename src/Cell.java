package src;

public class Cell {

    private boolean isMine=false;
    private boolean isRevealed=false;
    private boolean isFlagged =false;
    private int adjacentMines = 0;


    //getters
    public boolean isMine(){
        return isMine;
    }

    public boolean isRevealed(){
        return isRevealed;
    }

    public boolean isFlagged(){
        return isFlagged;
    }

    public int getadjacentMines(){
        return  adjacentMines;
    }



//setters
    public void setMine(boolean isMine){
        this.isMine=isMine;

    }

    public void setRevealed(boolean isRevealed){
        this.isRevealed=isRevealed;

    }

    public void setFlagged(boolean isFlagged){
        this.isFlagged=isFlagged;

    }

    public void setAdjacentMines(int adjacentMines){
        this.adjacentMines=adjacentMines;
    }




    
}
