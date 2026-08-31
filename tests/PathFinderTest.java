package pathforge;

import java.util.List;

public class PathFinderTest {

    public static void main(String[] args) {

        testFindPath();

        testAvoidsWall();

        testUnreachablePath();

        System.out.println();
        System.out.println("All PathFinder tests passed.");
    }

    // Test that A* can find a normal path
    private static void testFindPath() {

        char[][] map = {
            "#######".toCharArray(),
            "#.....#".toCharArray(),
            "#.....#".toCharArray(),
            "#.....#".toCharArray(),
            "#######".toCharArray()
        };

        PathFinder finder = new PathFinder(map);

        List<Node> path =
                finder.findPath(1, 1, 3, 5);

        if (path == null || path.isEmpty()) {

            throw new AssertionError(
                    "A* failed to find a valid path."
            );
        }

        System.out.println(
                "PASS: A* finds a valid path."
        );
    }

    // Test that A* does not walk through walls
    private static void testAvoidsWall() {

        char[][] map = {
            "########".toCharArray(),
            "#......#".toCharArray(),
            "#.####.#".toCharArray(),
            "#......#".toCharArray(),
            "########".toCharArray()
        };

        PathFinder finder = new PathFinder(map);

        List<Node> path =
                finder.findPath(1, 1, 1, 6);

        if (path == null || path.isEmpty()) {

            throw new AssertionError(
                    "A* could not find a path around the wall."
            );
        }

        for (Node node : path) {

            if (map[node.row][node.col] == '#') {

                throw new AssertionError(
                        "A* path incorrectly crosses a wall."
                );
            }
        }

        System.out.println(
                "PASS: A* avoids walls."
        );
    }

    // Test that A* correctly handles an unreachable destination
    private static void testUnreachablePath() {

        char[][] map = {
            "########".toCharArray(),
            "#...####".toCharArray(),
            "####...#".toCharArray(),
            "#......#".toCharArray(),
            "########".toCharArray()
        };

        PathFinder finder = new PathFinder(map);

        List<Node> path =
                finder.findPath(1, 1, 2, 5);

        if (path != null && !path.isEmpty()) {

            throw new AssertionError(
                    "A* returned a path when destination is unreachable."
            );
        }

        System.out.println(
                "PASS: Unreachable destination handled correctly."
        );
    }
}
