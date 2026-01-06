import java.util.Scanner;
import java.util.Stack;

public class TextEditor {

    private static String text = "";
    private static Stack<String> undoStack = new Stack<>();
    private static Stack<String> redoStack = new Stack<>();

    // fungsi write
    public static void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
        System.out.println("Teks berhasil ditambahkan.");
    }

    // fungsi undo
    public static void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
            System.out.println("Undo berhasil.");
        } else {
            System.out.println("Tidak ada yang bisa di-undo.");
        }
    }

    // fungsi redo
    public static void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
            System.out.println("Redo berhasil.");
        } else {
            System.out.println("Tidak ada yang bisa di-redo.");
        }
    }

    // fungsi show
    public static void show() {
        System.out.print("Isi Text Editor: ");
        System.out.println(text);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU TEXT EDITOR ===");
            System.out.println("1. Write");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show");
            System.out.println("5. Exit");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine(); // membersihkan buffer

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan teks: ");
                    String newText = input.nextLine();
                    write(newText);
                    break;
                case 2:
                    undo();
                    break;
                case 3:
                    redo();
                    break;
                case 4:
                    show();
                    break;
                case 5:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 5);

        input.close();
    }
}