public class EBook extends LibraryItem {
    private double fileSizeMB;

    public EBook(String title, String author, String id, boolean available, double fileSizeMB) {
        super(title, author, id, available);
        setFileSizeMB(fileSizeMB);
    }

    public double getFileSizeMB() { return fileSizeMB; }

    public void setFileSizeMB(double fileSizeMB) {
        if (fileSizeMB <= 0) throw new IllegalArgumentException("File size must be > 0");
        this.fileSizeMB = fileSizeMB;
    }

    @Override
    public String printDetails() {
        return "EBOOK -> " + toString() + " | Size: " + fileSizeMB + "MB";
    }
}

