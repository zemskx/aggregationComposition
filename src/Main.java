public class Main {
    public static void main(String [] args){

        Reader reader1 = new Reader("Artem", 18);

        Book book1 = new Book("zemskx", reader1);

        System.out.println(book1.bookname);
        System.out.println(book1.page.text);
        System.out.println(book1.reader.name);
    }
}
