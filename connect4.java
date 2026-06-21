   static final int ROWS = 7;
    static final int COLS = 9;
    static final char EMPTY = '.';
    static final char PLAYER1 = 'X';
    static final char PLAYER2 = 'O';
    static final int[] Directions= {0,1,1,0,1,1,1,-1};
    static final String HIGH_SCORE_FILE = "highscores.txt";

    static final String RESET = "\u001B[0m";
    static final String RED = "\u001B[31m";
    static final String BLUE = "\u001B[34m";
    static final String YELLOW = "\u001B[33m";

    static char[][] board = new char[ROWS][COLS];
    static boolean isVsComputer;
    static String name1;
    static String name2 = "Computer";
    static int totalMoves;

    static final List<String> playerNames = new ArrayList<>();
    static final List<Integer> playerScores = new ArrayList<>();

    // Initialize game board with empty cells
    private static void initializeBoard() {
        try {
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    board[i][j] = EMPTY;
                }
            }
            totalMoves = 0;
        } catch (Exception e) {
            System.out.println("Error initializing board.");
        }
    }

    // Clears the screen
    public static void clearConsole() {
        try {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        } catch (Exception e) {
            System.out.println("Error clearing console.");
        }
    }

    // Displays the current state of the game board
    public static void showBoard() {
        try {
            clearConsole();
            System.out.println(YELLOW + "Connect 4 Board:" + RESET);
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j < COLS; j++) {
                    switch (board[i][j]) {
                        case PLAYER1:
                            System.out.print(RED + board[i][j] + " " + RESET);
                            break;
                        case PLAYER2:
                            System.out.print(BLUE + board[i][j] + " " + RESET);
                            break;
                        default:
                            System.out.print(board[i][j] + " ");
                            break;
                    }
                }
                System.out.println();
            }
            for (int i = 1; i <= COLS; i++) System.out.print(i + " ");
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error displaying board.");
        }
    }

    // Checks if a column is full
    public static boolean isColumnFull(int col) {
        try {
            return board[0][col] != EMPTY;
        } catch (ArrayIndexOutOfBoundsException e) {
            return true;
        }
    }

    // Drops a disc in the selected column
    public static boolean dropDisc(int col, char symbol) {
        try {
            if (col < 0 || col >= COLS || isColumnFull(col)) 
                return false;
            for (int i = ROWS - 1; i >= 0; i--) {
                if (board[i][col] == EMPTY) {
                    board[i][col] = symbol;
                    totalMoves++;
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    // Checks all directions for a win (horizontal, vertical, diagonals)
    public static boolean checkWin(char symbol) {
        try {
            // Horizontal Check
            for (int i = 0; i < ROWS; i++) {
                for (int j = 0; j <= COLS - 4; j++) {
                    if (symbol == board[i][j] && symbol == board[i][j+1] &&
                        symbol == board[i][j+2] && symbol == board[i][j+3])
                        return true;
                }
            }
            // Vertical Check
            for (int j = 0; j < COLS; j++) {
                for (int i = 0; i <= ROWS - 4; i++) {
                    if (symbol == board[i][j] && symbol == board[i+1][j] &&
                        symbol == board[i+2][j] && symbol == board[i+3][j])
                        return true;
                }
            }
            // Diagonal Check (Left Handed)
            for (int i = 3; i < ROWS; i++) {
                for (int j = 0; j <= COLS - 4; j++) {
                    if (symbol == board[i][j] && symbol == board[i-1][j+1] &&
                        symbol == board[i-2][j+2] && symbol == board[i-3][j+3])
                        return true;
                }
            }
            // Diagonal Check (Right Handed)
            for (int i = 0; i <= ROWS - 4; i++) {
                for (int j = 0; j <= COLS - 4; j++) {
                    if (symbol == board[i][j] && symbol == board[i+1][j+1] &&
                        symbol == board[i+2][j+2] && symbol == board[i+3][j+3])
                        return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException e) {
            return false;
        }
    }

    // Checks if the board is completely filled
    public static boolean isBoardFull() {
        try {
            for (int col = 0; col < COLS; col++) {
                if (!isColumnFull(col)) return false;
            }
            return true;
        } catch (Exception e) {
            return true;
        }
    }

    // Load high scores from a file
    public static void loadHighScores() {
        try {
            File file = new File(HIGH_SCORE_FILE);
            if (!file.exists()) {
                System.out.println("File doesn't exists");
                return;
            }           
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(": ");
                    if (parts.length == 2) {
                        playerNames.add(parts[0]);
                        playerScores.add(Integer.valueOf(parts[1]));
                    }
                }
            } catch (IOException e) {
                System.out.println("Error reading scores.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error parsing scores.");
        }
    }

    // Save high scores to a file
    public static void saveHighScores() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(HIGH_SCORE_FILE))) {
            for (int i = 0; i < playerNames.size(); i++) {
                bw.write(playerNames.get(i) + ": " + playerScores.get(i));
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving scores.");
        }
    }

    // Updates a player's score (adds if new)
    public static void updateScore(String name, int score) {
        try {
            int idx = playerNames.indexOf(name);
            if (idx != -1) {
                playerScores.set(idx, playerScores.get(idx) + score);
            } else {
                playerNames.add(name);
                playerScores.add(score);
            }
            saveHighScores();
        } catch (Exception e) {
            System.out.println("Error updating score.");
        }
    }

    // Displays sorted scoreboard
    public static void showSortedHighScores() {
        try {
            List<Integer> indices = new ArrayList<>();
            for (int i = 0; i < playerNames.size(); i++) 
                indices.add(i);
            indices.sort((a, b) -> playerScores.get(b) - playerScores.get(a));
            System.out.println("\n--- Scoreboard ---");
            for (int idx : indices) {
                System.out.println(playerNames.get(idx) + ": " + playerScores.get(idx));
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error displaying scores.");
        }
    }

    // Scores based on total number of moves (less moves = higher score)
    public static int calculateScore() {
        try {
            if (totalMoves <= 10) 
                return 50;
            else if (totalMoves <= 25) 
                return 25;
            else 
                return 10;
        } catch (Exception e) {
            return 10;
        }
    }

   // AI logic for the computer's move decision
    public static int computerMove() {
        try {
            int bestCol = -1;
            int bestScore = Integer.MIN_VALUE;

            for (int col = 0; col < COLS; col++) {
                int row = getLowestEmptyRow(col);
                if (row == -1) 
                    continue; //no row is empty/column is full, move to next column
                
                // Prioritize center 3 columns in first 2 moves
                if (totalMoves < 2 && (col < COLS/2 - 1 || col > COLS/2 + 1)) 
                    continue;

                // 1st Priority (Own win)
                board[row][col] = PLAYER2;
                if (checkWin(PLAYER2)) {
                    board[row][col] = EMPTY;
                    return col;
                }

                // 2nd Priority (block opponent's win)
                board[row][col] = PLAYER1;
                if (checkWin(PLAYER1)) {
                    board[row][col] = EMPTY;
                    return col;
                }

                // Evaluating possible sequences and threats
                int myTwoInARow = countTwoInARow(row, col, PLAYER2);
                int opponentTwoInARow = countTwoInARow(row, col, PLAYER1);
                int myThreats = threats(row, col, PLAYER2);
                int opponentThreats = threats(row, col, PLAYER1);
                int myThreeInARow = countThreeInARow(row, col, PLAYER2);
                int opponentThreeInARow = countThreeInARow(row, col, PLAYER1);
                board[row][col] = EMPTY;

                int score = (myTwoInARow * 4) + (opponentTwoInARow * 3)+ (myThreats * 12) ;
                score += (opponentThreats * 8)+ (myThreeInARow * 10) + (opponentThreeInARow * 9);

                // more two in a row are favoured
                if (myTwoInARow >= 2) 
                    score += 5;

                // Don't make move in top of a column unless its score is high
                if (row == 0 && score < 10) 
                    continue;

                // Prefer columns close to centre
                int centerDist = Math.abs(col - (COLS / 2));
                score += (COLS - centerDist);

                // Change score and column if a better option found
                if (score > bestScore) {
                    bestScore = score;
                    bestCol = col;
                }
            }

            // If no strategic move found, go for center or random (used in starting moves)
            if (bestCol == -1 || isColumnFull(bestCol)) {
                int center = COLS / 2;
                if (!isColumnFull(center)) 
                    return center;

                Random rand = new Random();
                int col;
                do {
                    col = rand.nextInt(COLS);
                } while (isColumnFull(col));
                return col;
            }

            return bestCol;
        } catch (Exception e) {
            return COLS / 2;
        }
    }
    // Counts number of 2 in a row patterns for a player at a position
    public static int countTwoInARow(int row, int col, char player) {
        try {
            int count =0;
            // Direction pairs: right, down, down-right, down-left
            for(int i =0; i<Directions.length; i+=2){
                int dr = Directions[i];
                int dc = Directions[i+1];
                int inARow = 1;

                // Checks Forward , downward
                int r = row + dr;
                int c = col + dc;
                if (isInBounds(r, c) && board[r][c] == player) 
                    inARow++;

                // Checks Backward, upward
                r = row - dr; 
                c = col - dc;
                if (isInBounds(r, c) && board[r][c] == player) 
                    inARow++;

                if (inARow == 2) 
                    count++;
            }
            return count;
        } catch (Exception e) {
            return 0;
        }
    }

    public static int countThreeInARow(int row, int col, char player) {
        try {
            int count = 0;

            for (int i = 0; i < Directions.length; i += 2) {
                int dr = Directions[i];
                int dc = Directions[i+1];
                int inARow = 1;

                for (int j = 1; j <= 2; j++) {
                    int r = row + dr * j;
                    int c = col + dc * j;
                    if (isInBounds(r, c) && board[r][c] == player) {
                        inARow++;
                    }   
                    else 
                        break;
                }
                if (inARow == 3) 
                    count++;

                // Check the other direction
                inARow = 1;
                for (int j= 1; j <= 2; j++) {
                    int r = row - dr * j;
                    int c = col - dc * j;
                    if (isInBounds(r, c) && board[r][c] == player) {
                        inARow++;
                    } 
                    else 
                        break;
                }
                if (inARow == 3) 
                    count++;
            }
            return count;
        } catch (Exception e) {
            return 0;
        }
    }
    //Checks 3 in a row with an open end, two with two open ends, corners with 1 open end
    // defensive threats for own and offensive threats for opponent 
    public static int threats(int row, int col, char player) {
        try {
                int threats= 0;
                int openEnds=0;

            for(int i =0; i<Directions.length; i+=2){
                int dr = Directions[i];
                int dc = Directions[i+1];
                // Checks Forward , downward
                int r = row + dr;
                int c1= col + dc;
                int c2= col + (dc+1);
                int c3= col + (dc+2);
                int c4= col + (dc+3);
                if (isInBounds(r, c1) && isInBounds(r, c2) && isInBounds(r, c3) && isInBounds(r, c4)) {
                    if(board[r][c1] == player && board[r][c2] == player && board[r][c3] == player && board[r][c4] == EMPTY){
                        threats++;
                    }
                }
                if (isInBounds(r, c1) && isInBounds(r, c2) && isInBounds(r, c3) ) {
                    if(board[r][c1] == player && board[r][c2] == player && board[r][c3] == EMPTY){
                        openEnds++;
                    }
                }
                else if(isInBounds(r, c1) && isInBounds(r, c2) && (!isInBounds(r, c3))){
                    if(board[r][c1] == player && board[r][c2] == player){
                        threats++;
                    }
                }
                // Checks Backward, upward
                r = row - dr;
                c1= col - dc;
                c2= col - (dc+1);
                c3= col - (dc+2);
                c4= col - (dc+3);
                if (isInBounds(r, c1) && isInBounds(r, c2) && isInBounds(r, c3) && isInBounds(r, c4)) {
                    if(board[r][c1] == player && board[r][c2] == player && board[r][c3] == player && board[r][c4] == EMPTY){
                        threats++;
                    }
                }
                else if (isInBounds(r, c1) && isInBounds(r, c2) && isInBounds(r, c3) ) {
                    if(board[r][c1] == player && board[r][c2] == player && board[r][c3] == EMPTY){
                        openEnds++;
                    }
                }
                else if(isInBounds(r, c1) && isInBounds(r, c2) && (!isInBounds(r, c3))){
                    if(board[r][c1] == player && board[r][c2] == player){
                        threats++;
                    }
                }
                if(openEnds >0){
                    return openEnds;
                }
            }
            return threats;
        } catch (Exception e) {
            return 0;
        }
    }

    public static int getLowestEmptyRow(int col) {
        try {
            for (int row = ROWS - 1; row >= 0; row--) {
                if (board[row][col] == EMPTY) 
                    return row;
            }
            return -1;
        } catch (ArrayIndexOutOfBoundsException e) {
            return -1;
        }
    }

    public static boolean isInBounds(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS;
    }
    // Main game loop
    public static void startGame() {
        try (Scanner sc = new Scanner(System.in)) {
            loadHighScores();
            boolean exit = false;

            while (!exit) {
                try {
                    System.out.println("-------- Main Menu --------");
                    System.out.println("1. Start New Game");
                    System.out.println("2. View High Scores");
                    System.out.println("3. Exit");
                    System.out.print("Choose option: ");

                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter Player 1 name: ");
                            name1 = sc.nextLine();

                            boolean playAgain = false;
                            do {
                                try {
                                    System.out.println("Choose mode: 1 - PvP, 2 - PvC");
                                    isVsComputer = sc.nextInt() == 2;
                                    sc.nextLine();

                                    if (!isVsComputer) {
                                        System.out.print("Enter Player 2 name: ");
                                        name2 = sc.nextLine();
                                    }
                                     if (playAgain ==true && isVsComputer== true){
                                        name2 = "Computer";
                                    }

                                    initializeBoard();
                                    char symbol = PLAYER1;
                                    boolean won = false;
                                    showBoard();

                                    while (!won && !isBoardFull()) {
                                        try {
                                            int columnChoice;
                                            if (symbol == PLAYER1 || !isVsComputer) {
                                                System.out.print((symbol == PLAYER1 ? name1 : name2) + ", enter column (1-" + COLS + "): ");
                                                columnChoice = sc.nextInt() - 1;
                                            } else {
                                                columnChoice = computerMove();
                                                System.out.println("Computer chooses column: " + (columnChoice + 1));
                                            }

                                            if (!dropDisc(columnChoice, symbol)) {
                                                System.out.println("Invalid or full column. Try again.");
                                                continue;
                                            }

                                            showBoard();

                                            if (checkWin(symbol)) {
                                                System.out.println((symbol == PLAYER1 ? name1 : name2) + " wins!");
                                                won = true;
                                                if (symbol == PLAYER1 || !isVsComputer) {
                                                    int score = calculateScore();
                                                    updateScore((symbol == PLAYER1 ? name1 : name2), score);
                                                    System.out.println("Score: " + score);
                                                }
                                            } else {
                                                symbol = (symbol == PLAYER1) ? PLAYER2 : PLAYER1;
                                            }
                                        } catch (InputMismatchException e) {
                                            System.out.println("Invalid input. Please enter a number.");
                                            sc.nextLine();
                                        }
                                    }

                                    if (!won) System.out.println("It's a draw!");

                                    System.out.print("Play again? (Y/N): ");
                                    playAgain = sc.next().equalsIgnoreCase("Y");
                                    sc.nextLine();
                                } catch (InputMismatchException e) {
                                    System.out.println("Invalid input. Please try again.");
                                    sc.nextLine();
                                }

                            } while (playAgain);

                            try {
                                System.out.println("1. Back to Main Menu");
                                System.out.println("2. Exit");
                                System.out.print("Choose option: ");
                                int postGameChoice = sc.nextInt();
                                sc.nextLine();
                                if (postGameChoice == 2) {
                                    System.out.println("Goodbye! Thankyou for playing Champ");
                                    exit = true;
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Returning to main menu.");
                                sc.nextLine();
                            }
                            break;

                        case 2:
                            showSortedHighScores();
                            break;

                        case 3:
                            System.out.println("Goodbye! Thankyou for playing Champ");
                            exit = true;
                            break;

                        default:
                            System.out.println("Invalid option. Please choose again.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine();
                }
            }
        } catch (Exception e) {
            System.out.println("An unexpected error occurred.");
        }
    }

    public static void main(String[] args) {
        startGame();
    }


