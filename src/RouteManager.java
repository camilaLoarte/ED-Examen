public class RouteManager<T> implements IContainer<T> {

    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private Node current;

    @Override
    public void add(T element) {
        Node newNode = new Node(element);

        if (head == null) {
            head = tail = current = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    @Override
    public boolean remove(T element) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.equals(element)) {

                if (temp.prev != null)
                    temp.prev.next = temp.next;
                else
                    head = temp.next;

                if (temp.next != null)
                    temp.next.prev = temp.prev;
                else
                    tail = temp.prev;

                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void moveNext() {
        if (current != null && current.next != null)
            current = current.next;
    }

    public void movePrev() {
        if (current != null && current.prev != null)
            current = current.prev;
    }

    @Override
    public T get(String id) {
        return null; // No requerido para rutas
    }
}
