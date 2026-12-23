# Event Management System — Data Structures Project

**Students:** Bayan Muharram Hakami, Jilan Ali  Ali
**Group:** G1  
**Course:** Data Structures & Algorithms (Java)

A Java Swing desktop application for managing conferences, events, venues, sessions, speakers, and ticket registrations. The system operates entirely in memory using custom data structures implemented from scratch without `ArrayList` or external databases.

## Data Structures & Justification

1. **Doubly Linked List (`EventDoublyLinkedList`)**
    - Manages all events dynamically with `head`, `tail`, `next`, and `prev` pointers.
    - Chosen because events are frequently inserted, updated, and deleted without a fixed capacity, allowing O(1) tail insertion, direct node removal without shifting, and bidirectional traversal (forward and reverse via `prev`).
2. **Custom Generic Singly Linked List (`CustomSinglyLinkedList<T>`)**
    - Replaces Java's built-in `ArrayList` across the project to store venues, sessions, speakers, registrations, and tickets with full add, traversal, update, and remove operations.

## Evaluation Criteria Mapping

| Criterion | File(s) | Implemented Method(s) |
| :--- | :--- | :--- |
| **1. Appropriate Data Structure** | `src/datastructure/EventDoublyLinkedList.java`<br>`src/datastructure/CustomSinglyLinkedList.java` | Custom `Node` classes with `next`/`prev` pointers |
| **2. Add Operation** | `EventDoublyLinkedList.java`<br>`EventManager.java` | `addEvent()`, `addVenue()`, `addSession()`, `registerAttendeeToEvent()` |
| **3. Display Operation** | `EventDoublyLinkedList.java`<br>`EventDashboard.java` | `displayEvents()`, `displayEventsReverse()`, `toArray()`, `toArrayReverse()` |
| **4. Search & Update** | `EventDoublyLinkedList.java`<br>`EventManager.java` | `searchById()`, `searchByTitle()`, `updateEvent()`, `updateVenue()`, `updateSession()`, `updateTicket()` |
| **5. Delete Operation** | `EventDoublyLinkedList.java`<br>`CustomSinglyLinkedList.java` | `deleteEvent()`, `remove()`, `deleteVenue()`, `deleteSession()`, `deleteTicket()` |

## How to Run

1. Run `src/main/Main.java`.
2. The console runs an automated test covering all 5 operations (Add, Display, Search, Update, Delete).
3. Log in to the GUI with **Username:** `bayan` and **Password:** `1234` (or `admin` / `1234`).
4. Use **Manage Events** (including **Reverse Order** via `prev` traversal), **Registration & Tickets**, **Sessions & Speakers**, and **Venues & Halls** to test all CRUD operations.