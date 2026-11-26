package complitebuild;

import java.util.*;
import java.util.logging.Logger;

public class Library {

    private static final Logger logger =Logger.getLogger(Library.class.getName());

    private List<Media> medias= new ArrayList<>();
    private Map<String, Media> booksById = new HashMap<>();
    private List<Loan> loanHistory = new ArrayList<>();

    public boolean addMedia(Media media) {
        if(booksById.containsKey(media.getId())) {
           return false;
        }
        medias.add(media);
        booksById.put(media.getId(), medias);
        return true;
    }

    public Book getById(String id) {
        return booksById.get(id);
    }

    public List<Book> getSorted() {
        List<Book> sortedBooks = new ArrayList<>(medias);
        Collections.sort(sortedBooks);
        return sortedBooks;
    }

    public  Set<String> getBorrowers() {
        Set<String> borrowers = new HashSet<>();
        for(Loan loan : loanHistory) {
            borrowers.add(loan.getBorrower());
        }
        return borrowers;
    }

    public boolean borrow(String id, String borrower) {
        Book book = (id);
        if(book == null) {

            return false;
        }
        if (!book.borrow()){
            return false;
        }
        Loan loan = new Loan(book,borrower);
        loanHistory.add(loan);
        return true;
    }

}
