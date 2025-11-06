public class Publication {
    private static int nextId = 10001;
    private int publicationId, year;
    private String title , author ;
    private boolean available;

    Publication ( String t ,String a, int y) {
        title = t;      // First argument (n) initializes title
        author = a;     // Second argument (a) initializes author
        year = y;       // Third argument (p) initializes year
        publicationId = nextId;
        nextId++;
        available = true;

        if (title == "0") {
            year = 1970;
        } else {
            this.year = year;
        }
        // the getters for the attributes
        public int getPublicationId () {

        }
        public int getYear () {

        }
        public String getTitle () {

        }
        public String getAuthor () {
        }
        public boolean getAvaible(){

        }


    }
}
