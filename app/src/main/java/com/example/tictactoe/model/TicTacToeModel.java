package com.example.tictactoe.model;

public class TicTacToeModel {

    //3*3 game board represented as a 2 D array of chars
    private char[][] board;

    //Variable to track current player ('X' or 'O')
    private char currentPlayer;

    //Constructor initializes the board and sets the first player
    public TicTacToeModel() {

        board = new char[3][3];     // create 3 * 3 grid
        currentPlayer = 'X';        //Player X always starts
        resetBoard();       //Initialize all cells to empty
    }

    //Method to clear the board
    public void resetBoard(){
        //Loop through all cells
        for(int i  = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                board[i][j] = ' '; //Empty cells
            }
        }
    }

    //Getter for current player (X or 0)
    public char getCurrentPlayer(){
        return currentPlayer;
    }

    //Switch to the next Player
    public void switchPlayer(){
        //If X is current, switch to 0, else switch to X
        currentPlayer = (currentPlayer == 'X' ) ? 'O' : 'X';
    }

    //Attempt to make a move
    public boolean makeMove(int row, int col){
        //Check if cell is empty before placing a mark
        if(board[row][col] == ' '){
            board[row][col] = currentPlayer;       //Place current player's mark
            return true;        //Valid move
        }
        return false;       //Invalid move
    }

    //Check if a player has won
    public boolean checkWinner() {
        //Check each row for a win
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }

        //Check each column for a win
        for (int i = 0; i < 3; i++) {
            if (board[0][i] != ' ' && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return true;
            }
        }

        //check main diagonal(top-left to bottom-right)
        if (board[0][0] != ' ' && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }

        //Check secondary digonal (top right to bottom left)
        if (board[0][2] != ' ' && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }

        //No winner yet
        return false;

    }


    //Check if board is full(draw)
    public boolean isBoardFull() {
        //loop through all cells
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;   //Board is not full Found an empty spot
                }
            }
        }

        return true;    //no cell left empty
    }

    //Get mark at a specific cell
    public char getCellValue(int row, int col){
        return board[row][col];
    }
}
