public class Snake {

    private final int start;
    private final int end;

    public Snake(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getEnd() {
        return end;
    }

    public boolean isBite(int position) {
        return start == position;
    }
}
