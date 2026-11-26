package complitebuild;

public class Book extends  Media {

    private String id;
    private String title;
    private String author;
    private int year;
    private boolean borrowed;

    private Status status;

//    public Book(String id, String title, String author, int year) {
//        this.id = id;
//        this.title = title;
//        this.author = author;
//        this.year = year;
//        this.borrowed = false;
//        this.status = Status.AVAILABLE;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public String getTitle() {
//        return title;
//    }
//
//    public String getAuthor() {
//        return author;
//    }
//
//    public int getYear() {
//        return year;
//    }
//
//    public boolean isAvailable() {
//        return borrowed;
//    }
//
//    public boolean borrow(){
//        if(status != Status.AVAILABLE){
//            return false;
//        }
//        status =Status.BORROWED;
//        return true;
//    }
//
//    @Override
//
//    public String toString() {
//        return id + "\t" + title + "\t" + author + "\t" + year;
//    }
//
//    @Override
//    public int compareTo(Book other) {
//        return  getTitle().compareToIgnoreCase(other.getTitle());
//    }


    public Book(String id, String title, int year, String author) {
        super(id, title, year);

        this.author = author;
    }
    public  String getAuthor(){
        return author;
    }

    @Override
    public int loanDays() {
        return 28;
    }
    @Override

    public String toString() {
        return getId() + "|" + getTitle() + "|" + getAuthor() +  "|" + getStatus();
    }
}
