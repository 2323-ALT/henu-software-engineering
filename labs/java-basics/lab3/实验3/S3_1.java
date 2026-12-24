class Book {           //定义book类
    private String bookNo;
    private String bookTitle;
    private String author;
    private int yearPublished;

    //构造方法
    public Book(String bookNo, String bookTitle, String author, int yearPublished) {
        this.bookNo = bookNo;
        this.bookTitle = bookTitle;
        this.author = author;
        this.yearPublished = yearPublished;
    }

    public void showBookNo() {
        System.out.println("书号:" + bookNo);
    }

    public void showBookTitle() {
        System.out.println("书名:" + bookTitle);
    }

    public void showAuthor() {
        System.out.println("作者:" + author);
    }

    public void showYearPublished() {
        System.out.println("出版年份:" + yearPublished);
    }

    public void updateYearPublished(int newYear) {
        this.yearPublished = newYear;
    }
}
public class S3_1 {
    static void main(String[] args) {
        Book b1 = new Book("ISBN123456789", "JavaProgramming", "John Doe", 2024);
        Book b2 = new Book("ISBN987654321", "DataStructures", "Jane Smith", 2023);
        System.out.println("=== b1的信息 ===");
        b1.showBookNo();
        b1.showBookTitle();
        b1.showAuthor();
        b1.showYearPublished();

        System.out.println("\n=== b2的信息 ===");
        b2.showBookNo();
        b2.showBookTitle();
        b2.showAuthor();
        b2.showYearPublished();

        b1.updateYearPublished(2021);
        System.out.println("\n=== b1修改后的信息 ===");
        b1.showYearPublished();
    }
}




