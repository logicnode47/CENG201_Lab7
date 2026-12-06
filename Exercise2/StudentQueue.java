/**
 * Name: Furkan Bozkurt
 * Date: 30.11.2026
 */
package Exercise2;

public class StudentQueue {

    class Node {
        Student data;
        Node next;

        Node(Student data) {
            this.data = data;
        }
    }

    Node front;
    Node rear;

    //Check if the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }

    //Add a student to the rear.
    public void enqueue(Student s) {
        Node newNode = new Node(s);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    //Remove and return the first student.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }

        Student removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    //Display all waiting students.
    public void display() {
        Node current = front;

        System.out.println("\nWaiting Queue:");

        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}