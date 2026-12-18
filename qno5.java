
import java.util.Scanner;

public class qno5 {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int value = sc.nextInt();

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        Node current = head;
        Node temp = null;

        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            current = current.prev;
        }

        if (temp != null) {
            head = temp.prev;
        }

        Node forward = head;

        while (forward != null) {
            System.out.print(forward.data + " ");
            tail = forward;
            forward = forward.next;
        }

        System.out.println();

        Node backward = tail;

        while (backward != null) {
            System.out.print(backward.data + " ");
            backward = backward.prev;
        }

        sc.close();
    }
}
