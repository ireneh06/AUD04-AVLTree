import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AVLTreeTest {

    @Test
    void testConstructor() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertNull(tree.root);
        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
    }

    @Test
    void testSize() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);
        assertEquals(1, tree.size());

        tree.insert(20);
        assertEquals(2, tree.size());

        tree.insert(30);
        assertEquals(3, tree.size());

        tree.remove(20);
        assertEquals(2, tree.size());
    }

    @Test
    void testHeight() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertEquals(0, tree.height());

        tree.insert(10);
        assertEquals(1, tree.height());

        tree.insert(20);
        assertEquals(2, tree.height());

        tree.insert(30);
        assertEquals(2, tree.height());

        tree.insert(40);
        assertEquals(3, tree.height());
    }

    @Test
    void testHeightOfSubtree() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertEquals(2, tree.height(tree.root));
        assertEquals(1, tree.height(tree.root.left));
        assertEquals(1, tree.height(tree.root.right));

        assertEquals(0, tree.height(null));
    }

    @Test
    void testInsertSingleElement() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(42);

        assertEquals(1, tree.size());
        assertEquals(42, tree.root.data);
        assertNull(tree.root.parent);
        assertNull(tree.root.left);
        assertNull(tree.root.right);
    }

    @Test
    void testInsertMultipleElements() {
        AVLTree<Integer> tree = new AVLTree<>();

        int[] values = {50, 30, 70, 20, 40, 60, 80};

        for (int value : values) {
            tree.insert(value);
        }

        assertEquals(7, tree.size());
        assertEquals(50, tree.root.data);
    }

    @Test
    void testInsertNull() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertThrows(IllegalArgumentException.class,
                () -> tree.insert(null));

        assertEquals(0, tree.size());
    }

    @Test
    void testInsertNegativeValues() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(-10);
        tree.insert(-20);
        tree.insert(-5);

        assertEquals(3, tree.size());
        assertEquals(-10, tree.root.data);
    }

    @Test
    void testLLRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(30);
        tree.insert(20);
        tree.insert(10);

        assertEquals(20, tree.root.data);
        assertEquals(10, tree.root.left.data);
        assertEquals(30, tree.root.right.data);

        assertEquals(2, tree.height());
    }

    @Test
    void testRRRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);
        tree.insert(20);
        tree.insert(30);

        assertEquals(20, tree.root.data);
        assertEquals(10, tree.root.left.data);
        assertEquals(30, tree.root.right.data);

        assertEquals(2, tree.height());
    }

    @Test
    void testLRRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertEquals(20, tree.root.data);
        assertEquals(10, tree.root.left.data);
        assertEquals(30, tree.root.right.data);

        assertEquals(2, tree.height());
    }

    @Test
    void testRLRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);
        tree.insert(30);
        tree.insert(20);

        assertEquals(20, tree.root.data);
        assertEquals(10, tree.root.left.data);
        assertEquals(30, tree.root.right.data);

        assertEquals(2, tree.height());
    }

    @Test
    void testFindExistingRoot() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertEquals(20, tree.find(20));
    }

    @Test
    void testFindExistingLeftChild() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertEquals(10, tree.find(10));
    }

    @Test
    void testFindExistingRightChild() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertEquals(30, tree.find(30));
    }

    @Test
    void testFindNonExistingElement() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertNull(tree.find(99));
    }

    @Test
    void testFindInEmptyTree() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertNull(tree.find(10));
    }

    @Test
    void testFindNull() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertThrows(IllegalArgumentException.class,
                () -> tree.find(null));
    }

    @Test
    void testRemoveLeaf() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertTrue(tree.remove(10));

        assertEquals(2, tree.size());
        assertNull(tree.find(10));
        assertEquals(20, tree.root.data);
    }

    @Test
    void testRemoveNodeWithOneChild() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(5);

        assertTrue(tree.remove(10));

        assertEquals(2, tree.size());
        assertNull(tree.find(10));
        assertEquals(5, tree.root.left.data);
    }

    @Test
    void testRemoveNodeWithTwoChildren() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        assertTrue(tree.remove(20));

        assertEquals(2, tree.size());
        assertNull(tree.find(20));

        assertTrue(tree.find(10) != null);
        assertTrue(tree.find(30) != null);
    }

    @Test
    void testRemoveRoot() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);

        assertTrue(tree.remove(10));

        assertEquals(0, tree.size());
        assertEquals(0, tree.height());
        assertNull(tree.root);
    }

    @Test
    void testRemoveNonExistingElement() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);
        tree.insert(20);

        assertFalse(tree.remove(99));

        assertEquals(2, tree.size());
    }

    @Test
    void testRemoveFromEmptyTree() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertFalse(tree.remove(10));

        assertEquals(0, tree.size());
    }

    @Test
    void testRemoveNull() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertThrows(IllegalArgumentException.class,
                () -> tree.remove(null));
    }

    @Test
    void testToArrayEmptyTree() {
        AVLTree<Integer> tree = new AVLTree<>();

        assertArrayEquals(new Object[0], tree.toArray());
    }

    @Test
    void testToArraySingleElement() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(10);

        assertArrayEquals(
                new Object[]{10},
                tree.toArray()
        );
    }

    @Test
    void testToArrayPostorder() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(20);
        tree.insert(10);
        tree.insert(30);

        Object[] expected = {10, 30, 20};

        assertArrayEquals(expected, tree.toArray());
    }

    @Test
    void testToArrayAfterRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(30);
        tree.insert(20);
        tree.insert(10);

        Object[] expected = {10, 30, 20};

        assertArrayEquals(expected, tree.toArray());
    }

    @Test
    void testParentPointersAfterInsert() {
        AVLTree<Integer> tree = new AVLTree<>();

        int[] values = {50, 30, 70, 20, 40, 60, 80, 10};

        for (int value : values) {
            tree.insert(value);
        }

        assertTreeValid(tree);
    }

    @Test
    void testParentPointersAfterRotation() {
        AVLTree<Integer> tree = new AVLTree<>();

        tree.insert(30);
        tree.insert(10);
        tree.insert(20);

        assertTreeValid(tree);
    }

    @Test
    void testHeightsAfterMultipleInsertions() {
        AVLTree<Integer> tree = new AVLTree<>();

        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};

        for (int value : values) {
            tree.insert(value);
            assertTreeValid(tree);
        }
    }

    @Test
    void testHeightsAfterRemove() {
        AVLTree<Integer> tree = new AVLTree<>();

        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45};

        for (int value : values) {
            tree.insert(value);
        }

        int[] removeValues = {10, 20, 30, 50, 70};

        for (int value : removeValues) {
            assertTrue(tree.remove(value));
            assertTreeValid(tree);
        }
    }

    @Test
    void testMultipleRebalancingAfterRemove() {
        AVLTree<Integer> tree = new AVLTree<>();

        int[] values = {
                50, 30, 70, 20, 40, 60, 80,
                10, 25, 35, 45, 55, 65, 75, 90
        };

        for (int value : values) {
            tree.insert(value);
            assertTreeValid(tree);
        }

        int[] removeValues = {
                10, 20, 25, 30, 35, 40, 45, 50
        };

        for (int value : removeValues) {
            assertTrue(tree.remove(value));
            assertTreeValid(tree);
        }
    }

    private void assertTreeValid(AVLTree<Integer> tree) {
        if (tree.root != null) {
            assertNull(tree.root.parent);
        }


        int[] count = {0};

        int calculatedHeight = checkNode(
                tree.root,
                null,
                null,
                null,
                count
        );

        assertEquals(tree.size(), count[0]);
        assertEquals(tree.height(), calculatedHeight);
    }

    private int checkNode(
            AVLNode<Integer> node,
            AVLNode<Integer> expectedParent,
            Integer min,
            Integer max,
            int[] count) {

        if (node == null) {
            return 0;
        }

        count[0]++;

        assertSame(expectedParent, node.parent);

        if (min != null) {
            assertTrue(node.data > min);
        }

        if (max != null) {
            assertTrue(node.data < max);
        }

        int leftHeight = checkNode(
                node.left, node, min, node.data, count
        );

        int rightHeight = checkNode(
                node.right, node, node.data, max, count
        );

        int calculatedHeight = 1 + Math.max(leftHeight, rightHeight);

        assertEquals(calculatedHeight, node.height);

        assertTrue(
                Math.abs(leftHeight - rightHeight) <= 1,
                "AVL-Balance verletzt bei Knoten: " + node.data
        );

        return calculatedHeight;
    }
}