package datastructure;

import model.Event;

public class EventDoublyLinkedList {

    private static class Node {
        Event data;
        Node next;
        Node prev;

        Node(Event data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public EventDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int getSize() {
        return size;
    }

    // 1. Add Operation
    public boolean addEvent(Event event) {
        if (event == null || searchById(event.getEventId()) != null) {
            return false;
        }

        Node newNode = new Node(event);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
        return true;
    }

    // 2. Display Operation (Forward)
    public void displayEvents() {
        if (isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        Node current = head;
        while (current != null) {
            current.data.displayEventDetails();
            System.out.println("----------------------------------");
            current = current.next;
        }
    }

    // Display Operation (Reverse using prev pointer)
    public void displayEventsReverse() {
        if (isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        Node current = tail;
        while (current != null) {
            current.data.displayEventDetails();
            System.out.println("----------------------------------");
            current = current.prev;
        }
    }

    // 3. Search Operations
    public Event searchById(int eventId) {
        Node current = head;
        while (current != null) {
            if (current.data.getEventId() == eventId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public Event searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return null;
        }
        String query = keyword.trim().toLowerCase();
        Node current = head;
        while (current != null) {
            if (current.data.getTitle() != null &&
                    current.data.getTitle().toLowerCase().contains(query)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    // 4. Update Operation
    public boolean updateEvent(int eventId, String newTitle, String newCategory, String newStartDate, String newEndDate) {
        Event target = searchById(eventId);
        if (target == null) {
            return false;
        }
        if (newTitle != null && !newTitle.trim().isEmpty()) {
            target.setTitle(newTitle.trim());
        }
        if (newCategory != null && !newCategory.trim().isEmpty()) {
            target.setCategory(newCategory.trim());
        }
        if (newStartDate != null && !newStartDate.trim().isEmpty()) {
            target.setStartDate(newStartDate.trim());
        }
        if (newEndDate != null && !newEndDate.trim().isEmpty()) {
            target.setEndDate(newEndDate.trim());
        }
        return true;
    }

    // 5. Delete Operation (Covers empty, single node, head, middle, and tail)
    public boolean deleteEvent(int eventId) {
        if (isEmpty()) {
            return false;
        }

        Node current = head;
        while (current != null && current.data.getEventId() != eventId) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        if (current == head && current == tail) {
            head = null;
            tail = null;
        } else if (current == head) {
            head = head.next;
            head.prev = null;
        } else if (current == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }

        size--;
        return true;
    }

    // Traversal from head to tail using next pointer
    public Event[] toArray() {
        Event[] result = new Event[size];
        Node current = head;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.next;
        }
        return result;
    }

    // Traversal from tail to head using prev pointer
    public Event[] toArrayReverse() {
        Event[] result = new Event[size];
        Node current = tail;
        int index = 0;
        while (current != null) {
            result[index++] = current.data;
            current = current.prev;
        }
        return result;
    }
}