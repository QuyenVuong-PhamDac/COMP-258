package Lab5;

public class BinarySearchTree<T extends Comparable<T>> {

    private BSTNode<T> root;
    private int size;

    public BinarySearchTree() {

        root = null;
        size = 0;
    }

    public int getSize() {

        return size;
    }

    public void add(T data) {

        if (root == null) {

            root = new BSTNode<>(data);
        }

        else {

            root.add(data);
        }

        size++;
    }

    public boolean searchTree(T data) {

        if (root == null) {

            return false;
        }

        return root.searchTree(data);
    }

    public void printForward() {

        if (root != null) {

            root.printForward();
        }
    }

    public void printBackward() {

        if (root != null) {

            root.printBackward();
        }
    }

    public T getSmallest() {

        if (root == null) {

            return null;
        }

        return root.getSmallest();
    }

    public T getLargest() {

        if (root == null) {

            return null;
        }

        return root.getLargest();
    }
}