package libraryMgt;

public class Book {
    private String title;
    private String author;
    private int quantity;

    public Book(String title, String author, int quantity) {
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getQuantity() {
        return quantity;
    }

    //Add more copies
    public void addQuantity(int amount){
        this.quantity += amount;
    }

    public boolean borrowBook(){
        if (quantity > 0){
            quantity--;
            return true;
        }else {
            return false;
        }
    }
    /*
    public boolean borrowBook() {
    return Optional.of(quantity) //Optional: Wraps the quantity to handle the logic in a functional style.
                   .filter(q -> q > 0) //filter: Checks if the quantity is greater than 0.
                   .map(q -> --quantity) //map: Decrements the quantity if the condition is met.
                   .isPresent();  //isPresent: Returns true if the book was successfully borrowed, otherwise false.
     }
     */

    // Return a book (increase quant)
    public void returnBook(){
        quantity++;
    }

    @Override
    public String toString() {
        return String.format(
                "Book Details:\nTitle: %s\nAuthor: %s\nAvailable Quantity: %d",
                title != null ? title : "N/A",
                author != null ? author : "N/A",
                quantity
        );
    }
}
