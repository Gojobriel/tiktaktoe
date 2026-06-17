public class Game {
    public String[][] getGameArr() {
        return gameArr;
    }

    public void setGameArr(String[][] gameArr) {
        this.gameArr = gameArr;
    }

    private String[][] gameArr = new String[3][3];

    public void PrintGame()
    {
        for (int i = 0; i < gameArr.length; i++)
        {
            for (int j = 0; j < gameArr[i].length; j++)
            {
                System.out.print(gameArr[i][j]);
            }
            System.out.println();
        }
    }

    public String Turn()
    {
        int countX = 0;
        int countO = 0;

        for (int i = 0; i < gameArr.length; i++)  // Iterate over rows
        {
            for (int j = 0; j < gameArr[i].length; j++)  // Iterate over columns
            {
                if ("X".equals(gameArr[i][j]))
                {
                    countX++;
                }
                    else if ("O".equals(gameArr[i][j]))
                {
                    countO++;
                }
            }
        }
        if (countX == countO)
        {
            return "X";
        }
        else
        {
            return "O";
        }
    }
    public String CheckWinner()
    {
        int count = 0;
        // Check rows
        for (int i = 0; i < gameArr.length; i++)
        {
            if (gameArr[i][0] != null
                    && gameArr[i][0].equals(gameArr[i][1])
                    && gameArr[i][1].equals(gameArr[i][2]))
            {
                return gameArr[i][0];  // Return "X" or "O" if a winner is found
            }
        }

        // Check columns
        for (int i = 0; i < gameArr[i].length; i++)
        {
            if (gameArr[0][i] != null
                    && gameArr[0][i].equals(gameArr[1][i])
                    && gameArr[1][i].equals(gameArr[2][i]))
            {
                return gameArr[0][i];  // Return "X" or "O" if a winner is found
            }
        }

        // Check diagonals
        if (gameArr[0][0] != null
                && gameArr[0][0].equals(gameArr[1][1])
                && gameArr[1][1].equals(gameArr[2][2]))
        {
            return gameArr[0][0];  // Return "X" or "O" if a winner is found
        }

        if (gameArr[0][2] != null
                && gameArr[0][2].equals(gameArr[1][1])
                && gameArr[1][1].equals(gameArr[2][0]))
        {
            return gameArr[0][2];  // Return "X" or "O" if a winner is found
        }

        //check for tie
        for(int i = 0;  i < gameArr.length; i++)
        {
            for(int j = 0; j < gameArr[i].length; j++)
            {
                if(gameArr[i][j] != null)
                {
                    count++;
                }
            }
        }
        if(count == 9)
        {
            return "Tie!";
        }
        return null;  // No winner
    }

    public void Play(int x, int y){
        if(gameArr[x][y]==null){
            gameArr[x][y] = Turn();
        }
    }

}
