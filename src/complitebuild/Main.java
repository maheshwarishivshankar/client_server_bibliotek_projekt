package complitebuild;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Book book = new Book(1,"Pippi långstrump","Astrid Lindgren",1945);
//
//
//        System.out.println(book.getTitle());
//        System.out.println("Ledig " + book.isAvailable());
//
//        System.out.println(book);
//        boolean success  = book.borrow();

//        if(success){
//            complitebuild.Loan loan = new complitebuild.Loan((book,"Yahya");
//            System.out.println(loan);
//        }
//        System.out.println(book);

        Library library = new Library();


        library.addBook(new Book("1","Pippi långstrump",1945 ,"Astrid Lindgren"));
        library.addBook(new Book("2","Pippi långstrump",1945,"Astrid Lindgren"));
        library.addBook(new Book("3","Sagan om ringen",1950,"Tolkien"));
        library.addBook(new Book("4","Pippi långstrump",1945,"Astrid Lindgren"));
        library.addBook(new Book("5","Javautvekling",1980,"Yahya"));

        System.out.println("Katalog före lån");
        showCatalog(library);
        showPrints(library);

        System.out.println("Lån lyckades" + library.borrow("1","Maahi"));
        System.out.println("Lån lyckades" + library.borrow("2","Asuka"));
        System.out.println("Lån lyckades" + library.borrow("3","Shreeja"));

        System.out.println(" Alla lånetagare"+ library.getBorrowers());

        System.out.println("Katalog efter lån");
        for (Book book : library.getSorted()) {
            System.out.println(book);
        }



    }
}

/*
1- Klasser och object Done
*2 TDD Done
3- ENUM
4- Objectsamverkan
5 collection
6- Arv,interface,polymorpism
7-refactor,loggning,felsökning

*/

