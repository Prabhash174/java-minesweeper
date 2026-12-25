package src;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MineSweepGui extends JFrame{
 
    private Board board;
    private JButton[][] buttons;
    private JPanel cellPanel;
    private boolean gameOver=false;
   
   
    private JButton newgButton;
    private JButton insButton;
    private JButton clsButton;



    public MineSweepGui(Board board){

        this.board=board;
        buttons=new JButton[board.getRow()][board.getCol()];

        setTitle("Mine Sweeper by Prabhash");
        setSize(600,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel butPanel=new JPanel(new GridLayout(1,3,10,10));
        butPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        cellPanel= new JPanel(new GridLayout(board.getRow(),board.getCol(),10,10));
        cellPanel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        newgButton=new JButton("NEW GAME");
        insButton=new JButton("INSTRUCTIONS");
        clsButton=new JButton("CLOSE");

        newgButton.addActionListener(e->{
            showMode();
        });

        insButton.addActionListener(e->{
            showInstruction();
        });

        clsButton.addActionListener(e->{
            closeGame();
        });

        butPanel.add(newgButton);
        butPanel.add(insButton);
        butPanel.add(clsButton);

        for(int r=0; r<board.getRow();r++){
            for(int c=0; c<board.getCol();c++){

                JButton btn=new JButton();
                buttons[r][c]=btn;

                final int row=r;
                final int col=c;

                btn.addMouseListener(new MouseAdapter(){
                    @Override
                    public void mousePressed(MouseEvent e){
                        //
                        if (gameOver)
                        {
                            return;
                        }

                        if(SwingUtilities.isRightMouseButton(e)){
                            board.toggleFlag(row, col);
                            updateBoardUI(false);
                        }
                        else if(SwingUtilities.isLeftMouseButton(e)){
                            boolean safe=board.uncover(row,col);
                            if(!safe){
                                gameOver=true;
                                updateBoardUI(true);
                                JOptionPane.showMessageDialog(MineSweepGui.this,"Game over you hit a mine!","Game over",JOptionPane.WARNING_MESSAGE);
   
                            }

                            else {
                                updateBoardUI(false);
                                if (board.checkWin()) {
                                gameOver = true;
                                JOptionPane.showMessageDialog(MineSweepGui.this, "You Win!");
                                }
                            }

                        //
                    }
            }
        });
        
                cellPanel.add(buttons[r][c]);
            }
        }

        add(butPanel,BorderLayout.NORTH);
        add(cellPanel,BorderLayout.CENTER);




        setVisible(true);


    }

    // Main Button 01

    private void showMode(){
        JDialog modeDialog=new JDialog(this,"Select Game Mode",true);
        modeDialog.setSize(350,300);
        modeDialog.setLocationRelativeTo(this);
        modeDialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        modeDialog.setLayout(new BorderLayout());

        JLabel modhLabel=new JLabel("Choose Difficulty level");
        modhLabel.setHorizontalAlignment(SwingConstants.CENTER);
        modhLabel.setFont(new Font("Arial",Font.BOLD,20));
        

        JRadioButton easyButton    =new JRadioButton("EASY");
        JRadioButton mediumButton  =new JRadioButton("MEDIUM");
        JRadioButton hardButton  =new JRadioButton("HARD");

        ButtonGroup modeGroup= new ButtonGroup();
        modeGroup.add(easyButton);
        modeGroup.add(mediumButton);
        modeGroup.add(hardButton);
        easyButton.setSelected(true);

        JButton startButton=new JButton("START");
        JButton cancelButton=new JButton("CANCEL");

        JPanel headPanel=new JPanel();
        headPanel.add(modhLabel);



        headPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel centerPanel=new JPanel(new GridLayout(3,1,5,5));
        centerPanel.add(easyButton);
        centerPanel.add(mediumButton);
        centerPanel.add(hardButton);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel bottomPanel=new JPanel(new GridLayout(1,2,30,30));
        bottomPanel.add(startButton);
        bottomPanel.add(cancelButton);

        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        modeDialog.add(headPanel,BorderLayout.NORTH);
        modeDialog.add(centerPanel,BorderLayout.CENTER);
        modeDialog.add(bottomPanel,BorderLayout.SOUTH);



        //button functionality

        startButton.addActionListener(e->{
            modeDialog.dispose();

            if(easyButton.isSelected()){
                startNewGame(8,8,10);
            }
            else if(mediumButton.isSelected()){
                startNewGame(12, 12,20);
            }
            else {
            startNewGame(16, 16, 40);
    }

        });


        cancelButton.addActionListener(e->{
            modeDialog.dispose();
        });






        modeDialog.setVisible(true);

    }



    //Main Button 2

    private void showInstruction(){
        

        JLabel welcome=new JLabel("Welcome to the minesweeper!!!");
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setVerticalAlignment(SwingConstants.TOP);
        welcome.setFont(new Font("Arial",Font.BOLD,10));

        String instructions=("1.Left-click to reveal a cell.\n"
                            +"2.Right-click to flag a cell.\n"
                            +"3.Avoid the all mines.\n"
                            +"4.Reveal all safe cells to win");

        Object[] message={welcome,instructions};

        JOptionPane.showMessageDialog(this,message,"Game Instructions",JOptionPane.INFORMATION_MESSAGE);



    }

    //Main Button 3

    private void closeGame(){
        int response = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit","Exit", JOptionPane.YES_NO_OPTION);

        if (response==JOptionPane.YES_OPTION){
            dispose();
        }
    }


    private void startNewGame(int ROWS,int COLS,int MINE_COUNT){
        board = new Board(ROWS, COLS, MINE_COUNT);
        dispose();
        MineSweepGui newGame=new MineSweepGui(board);
        


    }

    private void updateBoardUI(boolean showMines){
        for(int r=0; r<board.getRow();r++){
            for(int c=0;c<board.getCol();c++){
                JButton buttn=buttons[r][c];

                if(showMines && board.isMine(r, c)){
                    buttn.setText("*");
                    buttn.setBackground(Color.red);
                }

                else if(board.isFlagged(r, c)){
                    buttn.setText("F");
                    buttn.setBackground(Color.YELLOW);
                }
                else if(board.isRevealed(r, c)){
                    int count=board.getAdjacentMines(r, c);
                    buttn.setText(count==0? "":String.valueOf(count));
                    buttn.setEnabled(false);
                    buttn.setBackground(Color.LIGHT_GRAY);

                }
                else{
                    buttn.setText("");
                    buttn.setBackground(null);
                }

            }
        }
    }













    public static void main(String[] args){

        SwingUtilities.invokeLater(()->{

            Board defaultBoard=new Board(8,8,10);
            MineSweepGui game=new MineSweepGui(defaultBoard);
        });

    }


}