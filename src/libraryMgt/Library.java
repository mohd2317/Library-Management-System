package libraryMgt;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Student> students = new ArrayList<>();

    // Add a new book to the library
    public void addBook(Book book){
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // Upgrade quantity of existing book
    public void  upgradeBookQuantity(String title, int amount){
        for (Book b : books){
            if (b.getTitle().equalsIgnoreCase(title)){
                b.addQuantity(amount);
                System.out.println("✅ Quantity updated successfully!");
                return;
            }
        }
        System.out.println("⚠️ Book not found!");
    }

    // Search for a book by title
    public void searchBook(String title){
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                System.out.println(b);
                return;
            }
        }
        System.out.println("⚠️ Book not found!");
    }

    // Show all available books
    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("📚 No books available in the library.");
            return;
        }
        System.out.println("📘 List of Books:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    // Register a new student
    public void registerStudent(Student student) {
        students.add(student);
        System.out.println("✅ Student registered successfully!");
    }

    // Show all registered students
    public void showAllStudents() {
        if (students.isEmpty()) {
            System.out.println("👩‍🎓 No students registered yet.");
            return;
        }
        System.out.println("🎓 Registered Students:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Check out (borrow) a book
    public void checkOutBook(String title, String studentId) {
        Book foundBook = null;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                foundBook = b;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println("⚠️ Book not found!");
            return;
        }


        boolean isStudentRegistered = students.stream()
                .anyMatch(s -> s.getSudentId().equalsIgnoreCase(studentId));

        if (!isStudentRegistered) {
            System.out.println("⚠️ Student not registered!");
            return;
        }

        if (foundBook.borrowBook()) {
            System.out.println("✅ Book checked out successfully!");
        } else {
            System.out.println("❌ No copies available for checkout!");
        }
    }

    // Check-in (return) a book
    public void checkInBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                System.out.println("✅ Book checked in successfully!");
                return;
            }
        }
        System.out.println("⚠️ Book not found!");
    }
}
