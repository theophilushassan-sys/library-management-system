package library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;
    private String publisher;

    public Magazine(String id, String title, String publisher, int issueNumber, int yearPublished) {
        super(id, title, yearPublished);
        this.publisher = publisher;
        this.issueNumber = issueNumber;
    }

    @Override
    public String getType() {
        return "Magazine";
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Publisher: %s, Issue: #%d", publisher, issueNumber);
    }

    public int getIssueNumber() { return issueNumber; }
    public String getPublisher() { return publisher; }
}
