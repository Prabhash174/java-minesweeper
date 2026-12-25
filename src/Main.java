package src;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){


        Scanner sc=new Scanner(System.in);
        ConsoleDashboard d1=new ConsoleDashboard(sc);
        Board b1=d1.giveBoard();
        d1.showInstructions();

        boolean gameOver=false;



        while(!gameOver){

            b1.display(false);
            

            System.out.print("Enter move (e.g. A1U or A1F) : ");
            String user=sc.nextLine().trim().toUpperCase();

            if(user.length() <3||user.length()>4){
                System.out.println("Invalid format! Use something like A1U.");
                continue;
            }

            char rowChar=user.charAt(0);
            char action=user.charAt(user.length()-1);
            String colsString=user.substring(1,user.length()-1);

            int colInt;
            try{
                colInt=Integer.parseInt(colsString)-1;

            }catch (NumberFormatException e) {
            System.out.println("Invalid column number!");
            continue;
            }

            int r=rowChar - 'A';
            int c=colInt;
            

            if(r<0|| r>=b1.getRow() || c<0 || c>=b1.getCol())
            {
                char maxRow = (char) ('A' + b1.getRow() - 1);
                System.out.println("Invalid coordinate! Row: A-" + maxRow + ", Col: 1-" + b1.getCol() + ".");
            }

            if( ! (action == 'U' || action=='F')){
                System.out.println("Invalid action! Use U (uncover) or F (flag).");
                continue;
            }

            

            
            

            if (action=='F'){
                b1.toggleFlag(r, c);
                continue;

            }

            if (b1.isFlagged(r, c)) {
            System.out.println("Remove the flag before uncovering this cell!");
            continue;
            }

            else{

                boolean safe = b1.uncover(r,c);
                

                if(!safe){
                    b1.display(true);
                    System.out.println("Game Over! You hit a mine.");
                    gameOver = true;
                    break;
                }
            }


            if(b1.checkWin()){
                b1.display(false);
                System.out.println("You Win!");
                gameOver = true;

            }

            
        }

        sc.close();
        
    } 
    
}
