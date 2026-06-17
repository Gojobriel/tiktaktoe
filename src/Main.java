class Main {
    public static void main(String[] args) {

        Game game = new Game();

        game.Play(0,0);
        game.Play(1,0);
        game.Play(0,1);
        game.Play(2,0);
        game.Play(0,2);


        game.PrintGame();
    }
}
