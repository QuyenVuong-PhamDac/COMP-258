package Lab4;

public class GenericLinkedList<T extends Comparable<T>> {

    private GenericListNode<T> items;
    private GenericListNode<T> current;
    private int size;

    public GenericLinkedList() {

        items = null;
        current = null;
        size = 0;
    }

    public GenericLinkedList(GenericListNode<T> node) {

        items = node;
        current = node;
        size = 1;
    }

    public int getSize() {

        return size;
    }

    public void start() {

        current = items;
    }

    public void advance() {

        if (current != null) {
            current = current.next;
        }
    }

    public T getCurrent() {

        if (current != null) {
            return current.getData();
        }

        return null;
    }

    public void addBefore(T nodeData) {

        GenericListNode<T> newNode =
                new GenericListNode<>(nodeData);

        if (items == null) {

            items = newNode;
            current = newNode;
        }
        else if (current == items) {

            newNode.next = items;
            items = newNode;
            current = newNode;
        }
        else {

            GenericListNode<T> temp = items;

            while (temp.next != current) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.next = current;
            current = newNode;
        }

        size++;
    }

    public void addAfter(T nodeData) {

        GenericListNode<T> newNode =
                new GenericListNode<>(nodeData);

        if (items == null) {

            items = newNode;
            current = newNode;
        }
        else {

            newNode.next = current.next;
            current.next = newNode;
        }

        size++;
    }

    public void removeCurrent() {

        if (current == null) {
            return;
        }

        if (current == items) {

            items = items.next;
            current = items;
        }
        else {

            GenericListNode<T> temp = items;

            while (temp.next != current) {
                temp = temp.next;
            }

            temp.next = current.next;
            current = current.next;
        }

        size--;
    }

    public void printCurrent() {

        if (current != null) {
            System.out.println(current.getData());
        }
    }

    public void printList() {

        GenericListNode<T> temp = items;

        while (temp != null) {

            System.out.println(temp.getData());

            temp = temp.next;
        }
    }

    public T FindMax() {

        if (items == null) {
            return null;
        }

        GenericListNode<T> temp = items;

        T max = temp.getData();

        while (temp != null) {

            if (temp.getData().compareTo(max) > 0) {
                max = temp.getData();
            }

            temp = temp.next;
        }

        return max;
    }

    public T Find(T obj) {

        GenericListNode<T> temp = items;

        while (temp != null) {

            if (temp.getData().equals(obj)) {
                return temp.getData();
            }

            temp = temp.next;
        }

        return null;
    }
}