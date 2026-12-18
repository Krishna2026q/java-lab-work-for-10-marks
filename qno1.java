
import java.util.Scanner;

public class qno1 {

    static class Node {

        int value;
        Node prev;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {

            Node node = new Node(sc.nextInt());
            node.prev = tail;

            if (tail == null) {
                head = node;
            } else {
                tail.next = node;
            }

            tail = node;
        }

        StringBuilder forward = new StringBuilder();

        for (Node current = head; current != null; current = current.next) {
            if (forward.length() > 0) {
                forward.append(' ');
            }
            forward.append(current.value);
        }

        StringBuilder backward = new StringBuilder();

        for (Node current = tail; current != null; current = current.prev) {
            if (backward.length() > 0) {
                backward.append(' ');
            }
            backward.append(current.value);
        }

        System.out.println(forward);
        System.out.println(backward);

        sc.close();
    }
}
