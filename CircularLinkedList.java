interface LinkedListADT {
    void tambahAkhir(String data);
    String hapusAwal();
    void tampilkan();
    boolean isEmpty();
    int getSize();
}


class CircularNode {
    String data;
    CircularNode next;

    public CircularNode(String data) {
        this.data = data;
        this.next = null;
    }
}


class CircularListImpl implements LinkedListADT {
    private CircularNode head;
    private int size;

    public CircularListImpl() {
        this.head = null;
        this.size = 0;
    }

    @Override
    public boolean isEmpty() { return head == null; }

    @Override
    public int getSize() { return size; }

    @Override
    public void tambahAkhir(String data) {
        CircularNode newNode = new CircularNode(data);
        if (isEmpty()) {
            head = newNode;
            newNode.next = head; // Melingkar: next menunjuk ke dirinya sendiri
        } else {
            CircularNode current = head;
            // Traverse hingga ke node terakhir (yang next-nya menunjuk ke head)
            while (current.next != head) { 
                current = current.next;
            }
            current.next = newNode;
            newNode.next = head; // Melingkar: newNode (tail baru) menunjuk kembali ke head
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
        
        if (head.next == head) {
            // Hanya ada satu node
            head = null;
        } else {
            // Cari tail
            CircularNode current = head;
            while (current.next != head) {
                current = current.next;
            }
            current.next = head.next; // Tail menunjuk ke node baru (setelah head lama)
            head = head.next; // Head pindah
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
        CircularNode current = head;
        System.out.print("List: ");
        
        // Gunakan do-while untuk memastikan node pertama ditampilkan, lalu berhenti di head
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != head);
        
        System.out.println("...kembali ke Head (Total elemen: " + size + ")");
    }
}


public class CircularLinkedList {
    public static void main(String[] args) {
        LinkedListADT list = new CircularListImpl();
        System.out.println("\n--- PENGUJIAN CIRCULAR LINKED LIST ---");
        list.tambahAkhir("Minggu");
        list.tambahAkhir("Senin");
        list.tambahAkhir("Selasa");
        
        list.tampilkan();
        
        list.hapusAwal();
        list.tampilkan();

        list.hapusAwal();
        list.hapusAwal();
        list.hapusAwal(); 
    }
}