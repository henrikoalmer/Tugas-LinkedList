interface LinkedListADT {
    void tambahAkhir(String data);
    String hapusAwal();
    void tampilkan();
    boolean isEmpty();
    int getSize();
}


class Node {
    String data; 
    Node next;

    public Node(String data) {
        this.data = data;
        this.next = null;
    }
}


class SinglyListImpl implements LinkedListADT { 
    private Node head;
    private int size;

    public SinglyListImpl() {
        this.head = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public void tambahAkhir(String data) {
        Node newNode = new Node(data);
        if (isEmpty()) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
        System.out.println("Ditambahkan: " + data);
    }

    @Override
    public String hapusAwal() {
        if (isEmpty()) {
            System.out.println("List kosong, tidak dapat menghapus.");
            return null;
        }
        String dataHapus = head.data;
        head = head.next;
        size--;
        System.out.println("Dihapus dari awal: " + dataHapus);
        return dataHapus;
    }

    @Override
    public void tampilkan() {
        if (isEmpty()) {
            System.out.println("List kosong.");
            return;
        }
        Node current = head;
        System.out.print("Linked List: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null (Total elemen: " + size + ")");
    }
}


public class SingleLinkedList {
    public static void main(String[] args) {
        // Menggunakan kelas implementasi yang baru bernama SinglyListImpl
        LinkedListADT daftarKata = new SinglyListImpl();

        System.out.println("--- Pengujian Single Linked List ---");
        System.out.println("List kosong? " + daftarKata.isEmpty());

        daftarKata.tambahAkhir("Meja");
        daftarKata.tambahAkhir("Kursi");
        daftarKata.tambahAkhir("Papan");

        daftarKata.tampilkan(); 

        String kataDihapus = daftarKata.hapusAwal(); 
        System.out.println("Kata yang dihapus: " + kataDihapus);

        daftarKata.tampilkan();
        System.out.println("Ukuran list: " + daftarKata.getSize());
    }
}
