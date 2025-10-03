package java.model.board.squares;

public class SendToJail extends Square {
    private final int jailPosition;

    public SendToJail(int position, int jailPosition) {
        super("Send To Jail", position);
        this.jailPosition = jailPosition;
    }

    public int getJailPosition() {
        return jailPosition;
    }
}