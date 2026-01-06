# Text Editor Sederhana

Program ini merupakan simulasi Text Editor sederhana yang dibuat menggunakan bahasa Java.  
Program ini mendukung fitur write, undo, redo, dan show dengan memanfaatkan struktur data Stack.

Program dibuat untuk memenuhi tugas mata kuliah Pemrograman Mahir dengan materi Stack dan Queue, namun pada implementasi ini hanya digunakan Stack karena fitur undo dan redo secara konsep memang menggunakan prinsip **LIFO (Last In First Out)**.

------------------------------------------------------------------------------------------------

## Fitur Program

Program ini memiliki 4 fitur utama:

1. **Write**  
   Menambahkan teks baru ke dalam text editor.

2. **Undo**  
   Mengembalikan isi teks ke isi sebelumnya.

3. **Redo**  
   Memulihkan pengembalian isi teks ke isi yang lebih baru.

4. **Show**  
   Menampilkan semua teks yang ditulis ke dalam text editor.

------------------------------------------------------------------------------------------------

## Konsep Struktur Data

- Program menggunakan **Stack** untuk:
  - `undoStack` → menyimpan riwayat teks sebelum perubahan
  - `redoStack` → menyimpan riwayat teks yang telah di-undo

- Setiap kali pengguna menulis teks:
  - Isi teks sebelumnya disimpan ke `undoStack`
  - `redoStack` dikosongkan

- **Queue tidak digunakan** karena tidak diperlukan dalam mekanisme undo dan redo.

------------------------------------------------------------------------------------------------

