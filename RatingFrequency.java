
public class RatingFrequency {
    public static void main(String[] args) {
        int[] ratings = { 2, 3, 4, 3, 5, 3, 4, 5, 2, 2,
                3, 3, 4, 5, 1, 2, 4, 1, 2, 5 };

        // Ratings run 1 to 5, so a 6-slot array (index 0 unused) holds the counts
        int[] frequency = new int[6];

        for (int rating : ratings) {
            frequency[rating]++;
        }

        System.out.println("RATING SCALE\tFREQUENCY OF OCCURRENCE");
        for (int scale = 5; scale >= 1; scale--) {
            System.out.println("    " + scale + "\t\t\t" + frequency[scale]);
        }
    }
}