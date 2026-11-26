package complitebuild;

public class Utility {

    public static void showCatalog(Library library) {
        for(Media media : library.getSorted()){

                System.out.println(media);
        }
    }


}
