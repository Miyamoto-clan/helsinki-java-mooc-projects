public class Book {
    private String title;
    private int pages;
    private int publication;

    public Book(String title, int pages, int publication) {
        this.title = title;
        this.pages = pages;
        this.publication = publication;
    }

    public String getTitle() {
        return this.title;
    }

    public int getPages() {
        return this.pages;
    }

    public int getPublication() {
        return this.pages;
    }

    @Override
    public String toString() {
        return this.title + ", " + this.pages + " pages, " + this.publication;
    }

}



