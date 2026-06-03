package Lab4;

public class GenericListNode<T extends Comparable<T>> {

    private T data;
    public GenericListNode<T> next;

    public GenericListNode() {

        data = null;
        next = null;
    }

    public GenericListNode(T nodeData) {

        data = nodeData;
        next = null;
    }

    public void setData(T nodeData) {

        data = nodeData;
    }

    public T getData() {

        return data;
    }
}