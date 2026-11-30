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

    public void insertEnd(Student student) {
        Node newNode = new Node(student);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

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

    public boolean updateGrade(int studentId, int newGrade) {
        Student student = search(studentId);
        if (student != null) {
            student.grade = newGrade;
            return true;
        }
        return false;
    }

    public boolean delete(int studentId) {
        Node current = head;
        while (current != null) {
            if (current.data.studentId == studentId) {
                if (current == head) {
                    head = head.next;
                    if (head != null) {
                        head.prev = null;
                    } else {
                        tail = null;
                    }
                } else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void displayForward() {
        Node current = head;
        System.out.println("\nStudent Records (Forward):");
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void selectionSort() {
        if (head == null) return;
        Node i = head;
        while (i != null) {
            Node minNode = i;
            Node j = i.next;
            while (j != null) {
                if (j.data.grade < minNode.data.grade) {
                    minNode = j;
                }
                j = j.next;
            }
            if (minNode != i) {
                Student temp = i.data;
                i.data = minNode.data;
                minNode.data = temp;
            }
            i = i.next;
        }
    }

    public void insertionSort() {
        if (head == null || head.next == null) return;
        Node i = head.next;
        while (i != null) {
            Student temp = i.data;
            Node current = i;
            Node prevNode = current.prev;
            while (prevNode != null && prevNode.data.grade > temp.grade) {
                prevNode.next.data = prevNode.data;
                current = prevNode;
                prevNode = current.prev;
            }
            current.data = temp;
            i = i.next;
        }
    }
}
