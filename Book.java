package Projects.Day10;

public class Book {
    private int bookId;
    private String title;
    private boolean issued;
    Book(){
        this.bookId=0;
        this.title="Unknown";
        this.issued=false;
    }
    Book(int bookId,String title){
        this.bookId=bookId;
        this.title=title;
        this.issued=false;

    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }
}
