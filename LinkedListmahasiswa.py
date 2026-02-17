class Node:
    def __init__(self, nim, nama):
        self.nim = nim
        self.nama = nama
        self.next = None

class LinkedListMahasiswa:
    def __init__(self):
        self.head = None
        self.count = 0  # Variabel count sesuai ketentuan

    def insert_at_beginning(self, nim, nama):
        new_node = Node(nim, nama)
        new_node.next = self.head
        self.head = new_node
        self.count += 1
        print("-> Data berhasil ditambahkan di awal.")

    def insert_at_position(self, nim, nama, pos):
        if pos < 1 or pos > self.count + 1:
            print(f"-> Posisi tidak valid! (Pilih 1 sampai {self.count + 1})")
            return
        
        if pos == 1:
            self.insert_at_beginning(nim, nama)
            return

        new_node = Node(nim, nama)
        temp = self.head
        for _ in range(pos - 2):
            temp = temp.next

        new_node.next = temp.next
        temp.next = new_node
        self.count += 1
        print(f"-> Data berhasil ditambahkan di posisi {pos}.")

    def insert_at_end(self, nim, nama):
        new_node = Node(nim, nama)
        if self.head is None:
            self.head = new_node
        else:
            temp = self.head
            while temp.next:
                temp = temp.next
            temp.next = new_node
        self.count += 1
        print("-> Data berhasil ditambahkan di akhir.")

    def delete_from_beginning(self):
        if self.head is None:
            print("-> Data kosong, tidak ada yang bisa dihapus.")
            return

        self.head = self.head.next
        self.count -= 1
        print("-> Data pertama berhasil dihapus.")

    def delete_given_position(self, pos):
        if self.head is None:
            print("-> Data kosong.")
            return
        
        if pos < 1 or pos > self.count:
            print(f"-> Posisi tidak valid! (Pilih 1 sampai {self.count})")
            return

        if pos == 1:
            self.delete_from_beginning()
            return

        temp = self.head
        for _ in range(pos - 2):
            temp = temp.next

        temp.next = temp.next.next
        self.count -= 1
        print(f"-> Data di posisi {pos} berhasil dihapus.")

    def delete_from_end(self):
        if self.head is None:
            print("-> Data kosong.")
            return

        if self.head.next is None:
            self.head = None
        else:
            temp = self.head
            while temp.next.next:
                temp = temp.next
            temp.next = None
            
        self.count -= 1
        print("-> Data terakhir berhasil dihapus.")

    def delete_first_occurrence(self, target_nim):
        if self.head is None:
            print("-> Data kosong.")
            return

        if self.head.nim == target_nim:
            self.head = self.head.next
            self.count -= 1
            print(f"-> Data dengan NIM {target_nim} berhasil dihapus.")
            return

        temp = self.head
        while temp.next and temp.next.nim != target_nim:
            temp = temp.next

        if temp.next is None:
            print("-> Data tidak ditemukan.")
        else:
            temp.next = temp.next.next
            self.count -= 1
            print(f"-> Data dengan NIM {target_nim} berhasil dihapus.")

    def show_data(self):
        if self.head is None:
            print("\n[ Data Mahasiswa Kosong ]")
            print(f"Total Data (Count): {self.count}")
            return

        print(f"\n--- Daftar Mahasiswa (Total: {self.count}) ---")
        temp = self.head
        urutan = 1
        while temp:
            print(f"{urutan}. NIM: {temp.nim} | Nama: {temp.nama}")
            temp = temp.next
            urutan += 1
        print("-" * 35)

# --- MENU UTAMA ---
if __name__ == "__main__":
    ll = LinkedListMahasiswa()
    
    while True:
        print("\n=== MENU LINKED LIST MAHASISWA ===")
        print("1. Insert at beginning")
        print("2. Insert at given position")
        print("3. Insert at end")
        print("4. Delete from beginning")
        print("5. Delete given position")
        print("6. Delete from end")
        print("7. Delete first occurrence")
        print("8. Show data")
        print("9. Exit")
        
        pilihan = input("Pilih menu (1-9): ")
        
        if pilihan == '1':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            ll.insert_at_beginning(nim, nama)
        elif pilihan == '2':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            pos = int(input(f"Masukkan posisi (1 - {ll.count + 1}): "))
            ll.insert_at_position(nim, nama, pos)
        elif pilihan == '3':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            ll.insert_at_end(nim, nama)
        elif pilihan == '4':
            ll.delete_from_beginning()
        elif pilihan == '5':
            pos = int(input(f"Masukkan posisi (1 - {ll.count}): "))
            ll.delete_given_position(pos)
        elif pilihan == '6':
            ll.delete_from_end()
        elif pilihan == '7':
            nim = input("Masukkan NIM yang akan dihapus: ")
            ll.delete_first_occurrence(nim)
        elif pilihan == '8':
            ll.show_data()
        elif pilihan == '9':
            print("Keluar dari program. Terima kasih!")
            break
        else:
            print("-> Pilihan tidak valid, silakan coba lagi.")