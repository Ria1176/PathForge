package pathforge;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PathFinder {

    private final char[][] dungeon;

    public PathFinder(char[][] dungeon) {
        this.dungeon = dungeon;
    }

    public List<Node> findPath(int startRow, int startCol,
                               int goalRow, int goalCol) {

        List<Node> openList = new ArrayList<>();
        List<Node> closedList = new ArrayList<>();

        Node startNode = new Node(startRow, startCol);
        Node goalNode = new Node(goalRow, goalCol);

        startNode.gCost = 0;
        startNode.hCost = calculateDistance(startNode, goalNode);
        startNode.calculateFCost();

        openList.add(startNode);

        while (!openList.isEmpty()) {

            Node currentNode = getLowestFCostNode(openList);

            if (currentNode.row == goalNode.row &&
                currentNode.col == goalNode.col) {

                return reconstructPath(currentNode);
            }

            openList.remove(currentNode);
            closedList.add(currentNode);

            List<Node> neighbours = getNeighbours(currentNode);

            for (Node neighbour : neighbours) {

                if (containsNode(closedList, neighbour)) {
                    continue;
                }

                int tentativeGCost =
                        currentNode.gCost + 1;

                Node existingNode =
                        findNode(openList, neighbour.row, neighbour.col);

                if (existingNode == null) {

                    neighbour.gCost = tentativeGCost;
                    neighbour.hCost =
                            calculateDistance(neighbour, goalNode);
                    neighbour.calculateFCost();

                    neighbour.parent = currentNode;

                    openList.add(neighbour);

                } else if (tentativeGCost < existingNode.gCost) {

                    existingNode.gCost = tentativeGCost;
                    existingNode.calculateFCost();
                    existingNode.parent = currentNode;
                }
            }
        }

        return Collections.emptyList();
    }

    private List<Node> getNeighbours(Node node) {

        List<Node> neighbours = new ArrayList<>();

        int[][] directions = {
            {-1, 0},  // Up
            {1, 0},   // Down
            {0, -1},  // Left
            {0, 1}    // Right
        };

        for (int[] direction : directions) {

            int newRow = node.row + direction[0];
            int newCol = node.col + direction[1];

            if (isWalkable(newRow, newCol)) {

                neighbours.add(new Node(newRow, newCol));
            }
        }

        return neighbours;
    }

    private boolean isWalkable(int row, int col) {

        if (row < 0 || row >= dungeon.length ||
            col < 0 || col >= dungeon[0].length) {

            return false;
        }

        return dungeon[row][col] != '#';
    }

    private int calculateDistance(Node a, Node b) {

        return Math.abs(a.row - b.row)
             + Math.abs(a.col - b.col);
    }

    private Node getLowestFCostNode(List<Node> nodes) {

        Node lowest = nodes.get(0);

        for (Node node : nodes) {

            if (node.fCost < lowest.fCost) {
                lowest = node;
            }
        }

        return lowest;
    }

    private boolean containsNode(List<Node> nodes, Node target) {

        return findNode(nodes, target.row, target.col) != null;
    }

    private Node findNode(List<Node> nodes, int row, int col) {

        for (Node node : nodes) {

            if (node.row == row && node.col == col) {
                return node;
            }
        }

        return null;
    }

    private List<Node> reconstructPath(Node goalNode) {

        List<Node> path = new ArrayList<>();

        Node current = goalNode;

        while (current != null) {

            path.add(current);
            current = current.parent;
        }

        Collections.reverse(path);

        return path;
    }
}