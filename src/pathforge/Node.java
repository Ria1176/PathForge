package pathforge;

public class Node {

    int row;
    int col;

    int gCost;
    int hCost;
    int fCost;

    Node parent;

    public Node(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public void calculateFCost() {
        fCost = gCost + hCost;
    }
}