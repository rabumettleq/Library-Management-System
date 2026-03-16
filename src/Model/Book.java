package Model;
public class Book {
    private int id;
    private String bookImagePath;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private String publishDate;
    private int copyCount;
    private int pageCount;
    private String publisher;
    private String language;

    
    public Book(String bookImagePath, String title, String author, String category, String isbn, String puplishDate, int copyCount, int pageCount, String publisher, String language) {
        this.bookImagePath = bookImagePath;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.publishDate = puplishDate;
        this.copyCount = copyCount;
        this.pageCount = pageCount;
        this.publisher = publisher;
        this.language = language;
    }
    
    
    public Book(int id, String bookImagePath, String title, String author, String category, String isbn, String puplishDate, int copyCount, int pageCount, String publisher, String language) {
        this.id = id;
        this.bookImagePath = bookImagePath;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.publishDate = puplishDate;
        this.copyCount = copyCount;
        this.pageCount = pageCount;
        this.publisher = publisher;
        this.language = language;
    }

    public Book(int aInt, String string, String string0, String string1, String string2, String string3, String string4, String string5) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    
    public String getBookImagePath() {
        return bookImagePath;
    }

    public void setBookImagePath(String bookImagePath) {
        this.bookImagePath = bookImagePath;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String puplishDate) {
        this.publishDate = puplishDate;
    }
    

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getCopyCount() {
        return copyCount;
    }

    public void setCopyCount(int copyCount) {
        this.copyCount = copyCount;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
}