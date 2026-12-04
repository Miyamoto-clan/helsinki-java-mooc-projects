public class Book {
    private String author;
    private String title;
    private int pageCount;

    public Book(String author, String title, int pageCount){
        this.author = author;
        this.title = title;
        this.pageCount = pageCount;
    }
    public String getAuthor() {
        return this.author;
    }
    public String getName() {
        return this.title;
    }
    public int getPages() {
        return this.pageCount;
    }

    @Override
    public String toString () {
        return this.author + ", " + this.title + ", " + this.pageCount + " pages";
    }
}
/*
Constructor public Book(String author, String name, int pages)
Method public String getAuthor() that returns the book's author's name.
Method public String getName() that returns the name of the book.
Method public int getPages() that returns the number of pages in the book.

 */