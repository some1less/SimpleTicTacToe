public enum PlayerEnum {
    NONE(0), PLAYER1(1), PLAYER2(2), DRAW(3);

    private final int val;

    PlayerEnum(final int val) {
        this.val = val;
    }

    public int getVal() {
        return val;
    }
}
