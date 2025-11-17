package ua.opnu;

public class BookData implements Comparable<BookData> {

    private String title;
    private String author;
    private int reviews;
    private double total;

    public BookData(String title, String author, int reviews, double total) {
        this.title = title;
        this.author = author;
        this.reviews = reviews;
        this.total = total;
    }

    public double getRating() {
        if (reviews == 0) return 0.0;
        return total / reviews;
    }

    public int compareTo(BookData other) {

        double myRating = this.getRating();
        double otherRating = other.getRating();

        if (myRating != otherRating) {
            return Double.compare(otherRating, myRating);
        }

        return this.title.compareTo(other.title);
    }

    public String toString() {
        return String.format("BookData title= " + title +", rating=" + getRating());
    }
}