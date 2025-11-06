public class Publication {
    private static int nextId = 10001;
    private int publicationId, year;
    private String title , author ;
    private boolean available;

    Publication ( String n ,String a, int p){
    title = n;      // First argument (n) initializes title
    author = a;     // Second argument (a) initializes author
    year = p;       // Third argument (p) initializes year
    publicationId = nextId;
    nextId++;
    available = true;
    }

}
