public class Book {

    // TODO 1: Declare private instance variables
    private String title;
    private String author;
    private int pages;
    private double price;

    // TODO 2: Default constructor
    public Book() {
        this.title = "Unknown Title";
        this.author = "Unknown Author";
        this.pages = 0;
        this.price = 0.0;
    }

    // TODO 3: Parameterized constructor
    public Book(String title, String author, int pages, double price) {
        setTitle(title);
        setAuthor(author);
        setPages(pages);
        setPrice(price);
    }

    // TODO 4: Copy constructor
    public Book(Book other) {
        if (other != null) {
            this.title = other.title;
            this.author = other.author;
            this.pages = other.pages;
            this.price = other.price;
        }
    }

    // TODO 5: Getter methods
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public double getPrice() {
        return price;
    }

    // TODO 6: Setter methods with validation
    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        }
    }

    public void setPages(int pages) {
        if (pages >= 0) {
            this.pages = pages;
        }
    }

    public void setPrice(double price) {
        if (price >= 0.0) {
            this.price = price;
        }
    }

    // TODO 7: Utility methods
    public double calculateReadingTime() {
        return (pages * 250.0) / 200.0;
    }

    public boolean isExpensive() {
        return price > 25.00;
    }

    public boolean isLongBook() {
        return pages > 300;
    }

    public double getPricePerPage() {
        return pages == 0 ? 0.0 : price / pages;
    }

    public void applyDiscount(double discountPercent) {
        if (discountPercent >= 0 && discountPercent <= 100) {
            price = price * (1 - discountPercent / 100.0);
        }
    }

    // TODO 8: Override methods
    @Override
    public String toString() {
        return String.format("Book: \"%s\" by %s (%d pages, $%.2f)", title, author, pages, price);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book other = (Book) obj;
        return pages == other.pages &&
                Double.compare(price, other.price) == 0 &&
                title.equals(other.title) &&
                author.equals(other.author);
    }
}
