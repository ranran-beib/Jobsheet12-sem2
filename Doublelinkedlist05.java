import org.w3c.dom.Node;

public class Doublelinkedlist05 {
    Node05 head;
    Node05 tail;

    public Doublelinkedlist05() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() { // isEmpty -> mengecek apakah linked list kosong
        return head == null;
    }

    public void addFirst(Mahasiswa05 data) { // addFirst -> menambahkan node baru di awal linked list
        Node05 newNode = new Node05(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void addLast(Mahasiswa05 data) { // addLast -> menambahkan node baru di akhir linked list
        Node05 newNode = new Node05(data);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void insertAfter(String keyNim, Mahasiswa05 data) { // insertAfter -> menyisipkan node baru setelah node dengan NIM terbaru
        Node05 current = head;
        while (current != null && !current.data.nim.equals(keyNim)) {
            current = current.next;
        }
 
        if (current == null) {
            System.out.println("Data dengan NIM " + keyNim + " tidak ditemukan.");
            return;
        }
 
        Node05 newNode = new Node05(data);
 
        // Jika current adalah tail, node baru ditambahkan di akhir
        if (current == tail) {
            newNode.prev = current;
            current.next = newNode;
            tail = newNode;
        } else {
            // Node baru disisipkan di tengah
            newNode.prev = current;
            newNode.next = current.next;
            current.next.prev = newNode;
            current.next = newNode;
        }
        System.out.println("Data berhasil disisipkan setelah NIM " + keyNim);
    }

    public Node05 search(String nim) { // search -> mencari node berdasarkan NIM
        Node05 current = head;
        while (current != null) {
            if (current.data.nim.equals(nim)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // MODIFIKASI : Menampilkan pesan jika kosong //
    public void print() { //print -> menampilkan semua data dari head ke tail
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
            return;
        }
 
        Node05 current = head;
        while (current != null) {
            current.data.tampil();
            System.out.println("----------------------------");
            current = current.next;
        }
    }

    public void printReverse() { // printReverse -> menampilkan semua data dari tail ke head
        if (isEmpty()) {
            System.out.println("Linked List masih kosong.");
            return;
        }
 
        System.out.println("=== Data Terbalik (Tail -> Head) ===");
        Node05 current = tail;
        while (current != null) {
            current.data.tampil();
            System.out.println("----------------------------");
            current = current.prev;
        }
    }

    // MODIFIKASI : Menampilkan data yang dihapus //
    public void removeFirst() { // removeFirst -> menghapus node di awal linked list
        if (isEmpty()) {
            System.out.println("Linked List kosong.");
            return;
        }
 
        System.out.println("Data berhasil dihapus.");
        head.data.tampil(); // Tampilkan data yang dihapus
 
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    // MODIFIKASI : Menampilkan data yang dihapus //
    public void removeLast() { // removeLast -> menghapus node di akhir linked list
        if (isEmpty()) {
            System.out.println("Linked List kosong.");
            return;
        }
 
        System.out.println("Data berhasil dihapus.");
        tail.data.tampil(); // Tampilkan data yang dihapus
 
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }
}
