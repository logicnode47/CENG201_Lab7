/**
 * Name: Furkan Bozkurt
 * Date: 30.11.2026
 */
package Exercise2;
public class Main {

    public static void main(String[] args) {

        StudentQueue waitingQueue = new StudentQueue();
        StudentDoublyList studentList = new StudentDoublyList();

        //Create five students.
        Student s1 = new Student(24444001, "Ali", 0);
        Student s2 = new Student(24444002, "Ayse", 0);
        Student s3 = new Student(24444003, "Mehmet", 0);
        Student s4 = new Student(24444004, "Zeynep", 0);
        Student s5 = new Student(24444005, "Can", 0);

        //Insert students into the doubly linked list.
        studentList.insertEnd(s1);
        studentList.insertEnd(s2);
        studentList.insertEnd(s3);
        studentList.insertEnd(s4);
        studentList.insertEnd(s5);

        //Add students to the waiting queue.
        waitingQueue.enqueue(s1);
        waitingQueue.enqueue(s2);
        waitingQueue.enqueue(s3);
        waitingQueue.enqueue(s4);
        waitingQueue.enqueue(s5);

        //Display the initial queue.
        waitingQueue.display();

        System.out.println("\n--- Grading Assignments ---");

        //Grade the first student.
        Student student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 80);
        System.out.println(student.name + " graded: " + student.grade);

        //Grade the second student.
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 95);
        System.out.println(student.name + " graded: " + student.grade);

        //Grade the third student.
        student = waitingQueue.dequeue();
        studentList.updateGrade(student.studentId, 65);
        System.out.println(student.name + "  graded: " + student.grade);

        //Display the remaining students.
        waitingQueue.display();

        //Search for a student.
        System.out.println("\n--- Search Student ---");
        Student found = studentList.search(24444004);
        if (found != null) {
            System.out.println("Student found: " + found);
        } else {
            System.out.println("Student not found.");
        }
        //Delete a student.
        System.out.println("\n--- Delete Student ---");
        if (studentList.delete(24444005)) {
            System.out.println("Student 24444005 deleted successfully.");
        } else {
            System.out.println("Student not found." );
        }
        //Display all student records.
        studentList.displayForward();
        //Apply Selection Sort.
        System.out.println("\n--- Selection Sort Result ---");
        studentList.selectionSort();
        studentList.displayForward();
        //Apply Insertion Sort.
        System.out.println("\n--- Insertion Sort Result ---" );
        studentList.insertionSort();
        studentList.displayForward();
    }
}
// Part D - Time Complexity
// Operation          Best       Worst
// Enqueue            O(1)       O(1)
// Dequeue            O(1)       O(1)
// Insert at end      O(1)       O(1)
// Search by ID       O(1)       O(n)
// Delete by ID       O(1)       O(n)
// Selection Sort     O(n^2)     O(n^2)
// Insertion Sort     O(n)       O(n^2)
// Selection Sort: O(n^2) in all cases because it always searches for the minimum.
// Insertion Sort: O(n) if already sorted, O(n^2) if reverse sorted.