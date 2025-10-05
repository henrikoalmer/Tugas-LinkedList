interface LinkedListADT {
    void tambahAkhir(String data);
    String hapusAwal();
    void tampilkan();
    boolean isEmpty();
    int getSize();
}


class DoubleNode {
    String data;
    DoubleNode next;
    DoubleNode prev; // Pointer ke node sebelumnya

    public DoubleNode(String data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}


class DoublyListImpl implements LinkedListADT {
    private DoubleNode head;
    private DoubleNode tail;
    private int size;

    public DoublyListImpl() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() { return head == null; }

    @Override
    public int getSize() { return size; }
    
    @Override
    public void tambahAkhir(String data) {
        DoubleNode newNode = new DoubleNode(data);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail; // Sambungan ganda
            tail = newNode;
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
        
        if (head == null) {
            tail = null; // List menjadi kosong
        } else {
            head.prev = null; // Putuskan sambungan 'prev' dari node baru
        }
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
        DoubleNode current = head;
        System.out.print("List (Head->Tail): ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("null (Total elemen: " + size + ")");
    }

    // Fitur tambahan (tidak ada di ADT): Tampilan terbalik
    public void tampilkanTerbalik() {
        if (isEmpty()) return;
        DoubleNode current = tail;
        System.out.print("List (Tail->Head): ");
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("null");
    }
}


public class DoublyLinkedList {
    public static void main(String[] args) {
        LinkedListADT list = new DoublyListImpl();
        System.out.println("\n--- PENGUJIAN DOUBLY LINKED LIST ---");
        list.tambahAkhir("Motor");
        list.tambahAkhir("Mobil");
        list.tambahAkhir("Kereta");
        
        list.tampilkan();
        
        // Memanggil metode khusus DoublyListImpl (harus di-cast atau dideklarasikan langsung)
        ((DoublyListImpl) list).tampilkanTerbalik(); 

        list.hapusAwal();
        list.tampilkan();
        ((DoublyListImpl) list).tampilkanTerbalik();
    }
}
