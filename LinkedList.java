import java.util.Scanner;

class Node {
    String nim;
    String nama;
    Node next;

    public Node(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.next = null;
    }
}

class LinkedListMahasiswa {
    Node head;
    int count;

    public LinkedListMahasiswa() {
        this.head = null;
        this.count = 0;
    }

    public void insertAtBeginning(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        newNode.next = head;
        head = newNode;
        count++;
        System.out.println("-> Data berhasil ditambahkan di awal.");
    }

    public void insertAtPosition(String nim, String nama, int pos) {
        if (pos < 1 || pos > count + 1) {
            System.out.println("-> Posisi tidak valid! (Pilih 1 sampai " + (count + 1) + ")");
            return;
        }

        if (pos == 1) {
            insertAtBeginning(nim, nama);
            return;
        }

        Node newNode = new Node(nim, nama);
        Node temp = head;
        for (int i = 0; i < pos - 2; i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        count++;
        System.out.println("-> Data berhasil ditambahkan di posisi " + pos + ".");
    }

    public void insertAtEnd(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        count++;
        System.out.println("-> Data berhasil ditambahkan di akhir.");
    }

    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("-> Data kosong, tidak ada yang bisa dihapus.");
            return;
        }
        head = head.next;
        count--;
        System.out.println("-> Data pertama berhasil dihapus.");
    }

    public void deleteGivenPosition(int pos) {
        if (head == null) {
            System.out.println("-> Data kosong.");
            return;
        }

        if (pos < 1 || pos > count) {
            System.out.println("-> Posisi tidak valid! (Pilih 1 sampai " + count + ")");
            return;
        }

        if (pos == 1) {
            deleteFromBeginning();
            return;
        }

        Node temp = head;
        for (int i = 0; i < pos - 2; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
        count--;
        System.out.println("-> Data di posisi " + pos + " berhasil dihapus.");
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("-> Data kosong.");
            return;
        }

        if (head.next == null) {
            head = null;
        } else {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
        count--;
        System.out.println("-> Data terakhir berhasil dihapus.");
    }

    public void deleteFirstOccurrence(String targetNim) {
        if (head == null) {
            System.out.println("-> Data kosong.");
            return;
        }

        if (head.nim.equals(targetNim)) {
            head = head.next;
            count--;
            System.out.println("-> Data dengan NIM " + targetNim + " berhasil dihapus.");
            return;
        }

        Node temp = head;
        while (temp.next != null && !temp.next.nim.equals(targetNim)) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("-> Data tidak ditemukan.");
        } else {
            temp.next = temp.next.next;
            count--;
            System.out.println("-> Data dengan NIM " + targetNim + " berhasil dihapus.");
        }
    }

    public void showData() {
        if (head == null) {
            System.out.println("\n[ Data Mahasiswa Kosong ]");
            System.out.println("Total Data (Count): " + count);
            return;
        }

        System.out.println("\n--- Daftar Mahasiswa (Total: " + count + ") ---");
        Node temp = head;
        int urutan = 1;
        while (temp != null) {
            System.out.println(urutan + ". NIM: " + temp.nim + " | Nama: " + temp.nama);
            temp = temp.next;
            urutan++;
        }
        System.out.println("-------------------------------------");
    }
}

public class LinkedList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedListMahasiswa ll = new LinkedListMahasiswa();
        int pilihan = 0;

        while (pilihan != 9) {
            System.out.println("\n=== MENU LINKED LIST MAHASISWA ===");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at given position");
            System.out.println("3. Insert at end");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete given position");
            System.out.println("6. Delete from end");
            System.out.println("7. Delete first occurrence");
            System.out.println("8. Show data");
            System.out.println("9. Exit");
            System.out.print("Pilih menu (1-9): ");
            
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan karakter newline (enter)

            String nim, nama;
            int pos;

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    ll.insertAtBeginning(nim, nama);
                    break;
                case 2:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    System.out.print("Masukkan posisi (1 - " + (ll.count + 1) + "): ");
                    pos = scanner.nextInt();
                    ll.insertAtPosition(nim, nama, pos);
                    break;
                case 3:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    ll.insertAtEnd(nim, nama);
                    break;
                case 4:
                    ll.deleteFromBeginning();
                    break;
                case 5:
                    System.out.print("Masukkan posisi (1 - " + ll.count + "): ");
                    pos = scanner.nextInt();
                    ll.deleteGivenPosition(pos);
                    break;
                case 6:
                    ll.deleteFromEnd();
                    break;
                case 7:
                    System.out.print("Masukkan NIM yang akan dihapus: ");
                    nim = scanner.nextLine();
                    ll.deleteFirstOccurrence(nim);
                    break;
                case 8:
                    ll.showData();
                    break;
                case 9:
                    System.out.println("Keluar dari program. Terima kasih!");
                    break;
                default:
                    System.out.println("-> Pilihan tidak valid, silakan coba lagi.");
            }
        }
        scanner.close();
    }
}