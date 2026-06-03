package Lab5;

public class BSTNode<T extends Comparable<T>> {

    private T data;
    private BSTNode<T> left;
    private BSTNode<T> right;

    public BSTNode(T data) {

        this.data = data;
    }

    public T getData() {

        return data;
    }

    public void setData(T data) {

        this.data = data;
    }

    public void add(T newData) {

        if (newData.compareTo(data) < 0) {

            if (left == null) {

                left = new BSTNode<>(newData);
            }

            else {

                left.add(newData);
            }
        }

        else {

            if (right == null) {

                right = new BSTNode<>(newData);
            }

            else {

                right.add(newData);
            }
        }
    }

    public boolean searchTree(T item) {

        if (item.equals(data)) {

            return true;
        }

        if (item.compareTo(data) < 0) {

            if (left == null) {
                return false;
            }

            return left.searchTree(item);
        }

        else {

            if (right == null) {
                return false;
            }

            return right.searchTree(item);
        }
    }

    public void printForward() {

        if (left != null) {
            left.printForward();
        }

        System.out.println(data);

        if (right != null) {
            right.printForward();
        }
    }

    public void printBackward() {

        if (right != null) {
            right.printBackward();
        }

        System.out.println(data);

        if (left != null) {
            left.printBackward();
        }
    }

    public T getSmallest() {

        if (left == null) {
            return data;
        }

        return left.getSmallest();
    }

    public T getLargest() {

        if (right == null) {
            return data;
        }

        return right.getLargest();
    }
}