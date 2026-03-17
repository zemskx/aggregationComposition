public class Book {

    String bookname;
    Page page;
    Reader reader;

    Book(String bookname, Reader reader){
        this.bookname = bookname;
        this.page = new Page(1, "Hello world");
        this.reader = reader;
    }
}
