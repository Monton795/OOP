package ru.vsu.cs.oop26.g13.yurshin_r_a.my_set_lib;

public class Task1 {

    static class Node {
        int value;
        Node next, prev;

        Node(int value) {
            this.value = value;
        }
    }

    static class DoublyList {
        Node head, tail;

        void add(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        void remove(int value) {
            Node current = head;
            while (current != null) {
                if (current.value == value) {
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    } else {
                        head = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    } else {
                        tail = current.prev;
                    }
                    return;
                }
                current = current.next;
            }
        }

        void print() {
            Node current = head;
            if (current == null) {
                System.out.println("Пусто");
                return;
            }
            while (current != null) {
                System.out.print(current.value);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    static class CircularList {
        Node tail;

        void add(int value) {
            Node newNode = new Node(value);
            if (tail == null) {
                tail = newNode;
                tail.next = tail;
            } else {
                newNode.next = tail.next;
                tail.next = newNode;
                tail = newNode;
            }
        }

        void remove(int value) {
            if (tail == null) return;

            Node current = tail.next;
            Node prev = tail;

            while (true) {
                if (current.value == value) {
                    if (current == tail && current == tail.next) {
                        tail = null;
                    } else {
                        prev.next = current.next;
                        if (current == tail) {
                            tail = prev;
                        }
                    }
                    return;
                }
                prev = current;
                current = current.next;

                if (current == tail.next) {
                    break;
                }
            }
        }

        void print() {
            if (tail == null) {
                System.out.println("Пусто");
                return;
            }
            Node current = tail.next;
            while (true) {
                System.out.print(current.value);
                current = current.next;
                if (current == tail.next) {
                    break;
                }
                System.out.print(" -> ");
            }
            System.out.println(" -> (голова: " + tail.next.value + ")");
        }
    }

    public static void main(String[] args) {
        DoublyList a = new DoublyList();
        CircularList b = new CircularList();

        for (int i : new int[]{10, 20, 30}) {
            a.add(i);
            b.add(i);
        }

        System.out.println("Двусвязный список:");
        a.print();

        System.out.println("Циклический список:");
        b.print();

        a.remove(20);
        b.remove(20);

        a.add(40);
        b.add(40);

        System.out.println("После удаления 20 и добавления 40:");
        a.print();
        b.print();
    }
}