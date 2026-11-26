package complitebuild;

import java.time.LocalDate;

public class Loan {
    private  Media media;
    private String borrower;
    private LocalDate borrowOn ;
    private LocalDate dueDate;

    public Loan(Media media, String borrower) {
        this.media = media;
        this.borrower = borrower;
        this.borrowOn = LocalDate.now();
        this.dueDate = borrowOn.plusDays(28);
    }

    public String getBorrower() {
        return borrower;
    }

    public LocalDate getBorrowOn() {
        return borrowOn;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isOverdue(LocalDate today){
        return today.isAfter(dueDate);
    }
    @Override
    public String toString() {

        return media.getTitle() + "lånades av" + borrower + "åter senast" + dueDate;
    }
}
