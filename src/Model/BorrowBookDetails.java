package Model;

import java.sql.Date;

public class BorrowBookDetails {
    private int userId;
    private String userName;
    private String userImage;
    private int bookId;
    private String bookTitle;
    private String bookImage;
    private String status;
    private String deliverDate;
    
    public BorrowBookDetails(int userId, String userName, String userImage, int bookId, String bookTitle, String bookImage, String status, String deliverDate) {
        this.userId = userId;
        this.userName = userName;
        this.userImage = userImage;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.bookImage = bookImage;
        this.status = status;
        this.deliverDate = deliverDate;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserImage() {
        return userImage;
    }

    public void setUserImage(String userImage) {
        this.userImage = userImage;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBookImage() {
        return bookImage;
    }

    public void setBookImage(String bookImage) {
        this.bookImage = bookImage;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDeliverDate() {
        return deliverDate;
    }

    public void setDeliverDate(String deliverDate) {
        this.deliverDate = deliverDate;
    }

    
    
    
    
}
