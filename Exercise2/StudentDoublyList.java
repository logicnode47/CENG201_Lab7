/**
 * Name: Furkan Bozkurt
 * Date: 30.11.2026
 */
package Exercise2;
public class StudentDoublyList {

    class Node {
        Student data;
        Node next;
        Node prev;

        Node(Student data) {
            this.data = data;
        }
    }

    Node head;
    Node tail;

    //Insert a student at the end.
    public void insertEnd(Student student) {
        Node newNode = new Node(student);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    //Search for a student by ID.
    public Student search(int studentId) {
        Node current = head;

        while (current != null) {
            if (current.data.studentId == studentId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    //Update the grade of a student.
    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);

        if (student != null) {
            student.grade = newGrade;
            return true;
        }

        return false;
    }

    //Delete a student by ID.
    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {

                if (current == head) {
                    head = current.next;
                } else {
                    current.prev.next = current.next;
                }

                if (current == tail) {
                    tail = current.prev;
                } else {
                    current.next.prev = current.prev;
                }

                return true;
            }

            current = current.next;
        }

        return false;
    }

    //Display records from head to tail.
    public void displayForward() {
        Node current = head;

        System.out.println("\nStudent Records (Forward):");

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    //Display records from tail to head.
    public void displayBackward() {
        Node current = tail;
        System.out.println("\nStudent Records (Backward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

    //Sort students using Selection Sort.
    public void selectionSort() {
        Node current = head;
        while (current != null) {
            Node min = current;
            Node temp = current.next;
            //Find the student with the minimum grade.
            while (temp != null) {
                if (temp.data.grade < min.data.grade) {
                    min = temp;
                }

                temp = temp.next;
            }

            //Swap the student references.
            Student student = current.data;
            current.data = min.data;
            min.data = student;

            current = current.next;
        }
    }

    //Sort students using Insertion Sort.
    public void insertionSort() {

        if (head == null) {
            return;
        }
        Node current = head.next;

        while (current != null) {
            Node temp = current;
            //Move the student to the correct position.
            while (temp.prev != null &&
                    temp.data.grade < temp.prev.data.grade) {

                Student student = temp.data;
                temp.data = temp.prev.data;
                temp.prev.data = student;

                temp = temp.prev;
            }

            current = current.next;
        }
    }
}