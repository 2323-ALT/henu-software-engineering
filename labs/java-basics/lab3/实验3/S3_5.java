class Book1 {
    private String bookName;
    private boolean isBorrowed;
    public Book1 (String bookName) {
        this.bookName = bookName;
        this.isBorrowed = false;
    }

    public String getBookName() {
        return bookName;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }
}

class Student {
    private String studentName;
    public Student(String studentName) {
        this.studentName = studentName;
    }

    public void borrowBook(Book1 book) {
        if(!book.isBorrowed()) {
            book.setBorrowed(true);
            System.out.println(this.studentName + "借到了" + book.getBookName() + "书");
        } else {
            System.out.println(this.studentName + "没有借到" + book.getBookName() + "书");
        }
    }
}

public class S3_5 {
    static void main(String[] args) {
        Book1 b1 = new Book1("Java编程思想");
        Book1 b2 = new Book1("数据结构");

        Student stu = new Student("张三");

        stu.borrowBook(b1);
        stu.borrowBook(b1);
        stu.borrowBook(b2);

    }
}
