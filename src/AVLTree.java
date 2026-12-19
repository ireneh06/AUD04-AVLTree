import static java.lang.Math.abs;
import static java.lang.Math.max;

public class AVLTree<T extends Comparable<T>> {
    protected AVLNode<T> root;
    protected int size;

    // Initializes the AVL-tree.
    public AVLTree() {
        root = null;
        size = 0;
    }

    // Returns the number of elements stored in the AVL-tree.
    public int size() {
        return size;
    }

    // Returns the height of the tree in O(1).
    public int height() {
        if (root == null)
            return 0;
        return root.height;
    }

    // Inserts the element elem into the AVL-tree (null elements are not allowed)
    public void insert(T elem) throws IllegalArgumentException {
        if (elem == null)
            throw new IllegalArgumentException();
        if (root == null) {
            root = new AVLNode<>(elem);
            size++;
            root.height = 1;
            return;
        }

        AVLNode<T> node = root;
        AVLNode<T> newNode = new AVLNode<>(elem);
        newNode.height = 1;
        while (true) {
            if (elem.compareTo(node.data) < 0) {
                if (node.left != null) node = node.left;
                else {
                    node.left = newNode;
                    newNode.parent = node;
                    size++;
                    break;
                }
            } else if (elem.compareTo(node.data) > 0) {
                if (node.right != null) node = node.right;
                else {
                    node.right = newNode;
                    newNode.parent = node;
                    size++;
                    break;
                }
            } else return; // duplicate element
        }
        rebalanceAfterInsert(newNode);
    }

    // Returns the first element with key, null if it was not found
    public T find(T key) throws IllegalArgumentException {
        if (key == null)
            throw new IllegalArgumentException();
        return find(key, root);
    }


    // Removes the first element with the key, returns true if it was found
    public boolean remove(T key) throws IllegalArgumentException {
        if (key == null)
            throw new IllegalArgumentException();
        if (root == null) return false;

        AVLNode<T> runner = root;
        AVLNode<T> parent = null;

        // Search Node
        while (runner != null && key.compareTo(runner.data) != 0) {
            parent = runner;
            if (key.compareTo(runner.data) < 0) runner = runner.left;
            else runner = runner.right;
        }

        if (runner == null) return false; // Node not found

        // 1.Case: No Child
        if (runner.left == null && runner.right == null) {
            if (runner == root) root = null;
            else if (parent.left == runner) parent.left = null;
            else parent.right = null;
            runner.parent = null;
        } else if (runner.left == null || runner.right == null) {
            // 2. Case: One children
            AVLNode<T> child = (runner.left != null) ? runner.left : runner.right;

            if (runner == root) root = child;
            else if (parent.left == runner) parent.left = child;
            else parent.right = child;
            child.parent = parent;
            runner.parent = null;

            // 3. Case: Two children
        } else {
            AVLNode<T> minParent = runner;
            AVLNode<T> min = runner.right;

            while (min.left != null) {
                minParent = min;
                min = min.left;
            }

            runner.data = min.data;

            if (minParent.left == min) minParent.left = min.right;
            else minParent.right = min.right;
            if (min.right != null) min.right.parent = minParent;
            parent = minParent;
        }

        size--;

        AVLNode<T> current = parent;

        while (current != null) {
            updateHeight(current);

            int balance = getBalance(current);
            if (balance < -1 || balance > 1) {
                rebalanceNode(current);
            }

            current = current.parent;
        }

        return true;
    }

    // Returns an array representation of the stored elements
    // (Postorder-traversal).
    public Object[] toArray() {
        T[] returnArray = (T[]) new Comparable[size];

        toArrayPostOrder(returnArray, root, 0);
        return returnArray;
    }

    private T find(T val, AVLNode<T> n) {
        if (n == null) return null;

        int cmp = val.compareTo(n.data);

        if (cmp == 0) return n.data;
        if (cmp > 0) return find(val, n.right);
        else return find(val, n.left);
    }

    private void rebalanceNode(AVLNode<T> z){
        AVLNode<T> y;
        AVLNode<T> x;

        // subtree with greater height is y
        if (height(z.left) > height(z.right)) {
            y = z.left;
        } else {
            y = z.right;
        }

        // subtree of y with greater height is x
        if (height(y.left) > height(y.right)) {
            x = y.left;
        } else if (height(y.left) < height(y.right)) {
            x = y.right;
        } else { // children height are equal
            if(y == z.left){
                x = y.left;
            } else {
                x = y.right;
            }
        }

        restructure(x,y,z);
    }

    private int getBalance(AVLNode<T> current){
        return height(current.right) - height(current.left);
    }

    private int toArrayPostOrder(T[] arr, AVLNode<T> temp, int i) {
        if (temp == null) return i;
        i = toArrayPostOrder(arr, temp.left, i);
        i = toArrayPostOrder(arr, temp.right, i);
        arr[i++] = temp.data;
        return i;
    }

    // Helper method which returns the height of the subtree n.
    int height(AVLNode<T> n) {
        if(n == null)
            return 0;
        return n.height;
    }

    private void restructure(AVLNode<T> x, AVLNode<T> y, AVLNode<T> z) {
        AVLNode<T> a, b, c; // a < b < c
        AVLNode<T> t0, t1, t2, t3; // subtrees

        if (y == z.left) {
            if (x == y.left) {          // LL
                a = x; b = y; c = z;
                t0 = x.left;  t1 = x.right; t2 = y.right; t3 = z.right;
            } else {                    // LR
                a = y; b = x; c = z;
                t0 = y.left;  t1 = x.left;  t2 = x.right; t3 = z.right;
            }
        } else {
            if (x == y.left) {          // RL
                a = z; b = x; c = y;
                t0 = z.left;  t1 = x.left;  t2 = x.right; t3 = y.right;
            } else {                    // RR
                a = z; b = y; c = x;
                t0 = z.left;  t1 = y.left;  t2 = x.left;  t3 = x.right;
            }
        }

        b.parent = z.parent; //z is grandparent node, therefore renaming required
        if(z.parent == null)
            root = b;
        else if (z.parent.right == z) {
            z.parent.right = b;
        } else {
            z.parent.left = b;
        }
        b.left = a;
        a.parent = b;
        b.right = c;
        c.parent = b;

        a.left = t0;
        if (t0 != null)
            t0.parent = a;

        a.right = t1;
        if (t1 != null)
            t1.parent = a;

        c.left = t2;
        if (t2 != null)
            t2.parent = c;

        c.right = t3;
        if (t3 != null)
            t3.parent = c;

        updateHeight(a);
        updateHeight(c);
        updateHeight(b);
    }

    private void updateHeight(AVLNode<T> n){
        if(n == null)
            return;
        n.height = 1 + max(height(n.left), height(n.right));
    }

    private void rebalanceAfterInsert(AVLNode<T> newNode){
        AVLNode<T> x = newNode;
        AVLNode<T> y = newNode.parent;

        while(y != null && y.parent != null) {
            AVLNode<T> z = y.parent;
            updateHeight(y);
            updateHeight(z);
            // height of x ist automatically 1
            if(abs(getBalance(z)) > 1){
                restructure(x, y, z);
                return;
            }
            x = y;
            y = z;
        }
        if(y != null) updateHeight(y); //why
    }
}