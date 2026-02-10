import java.awt.Rectangle;
import java.util.ArrayList;

/**
 * Program that uses BigRectangleFilter to display rectangles with large perimeters
 */
public class BigRectLister {

    public static void main(String[] args) {
        // Create ArrayList of 10 Rectangles
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        // Add rectangles with small perimeters (< 10)
        rectangles.add(new Rectangle(1, 1, 1, 1));  // Perimeter = 2*(1+1) = 4
        rectangles.add(new Rectangle(0, 0, 2, 1));  // Perimeter = 2*(2+1) = 6
        rectangles.add(new Rectangle(5, 5, 1, 2));  // Perimeter = 2*(1+2) = 6
        rectangles.add(new Rectangle(2, 2, 2, 0));  // Perimeter = 2*(2+0) = 4

        // Add rectangles with large perimeters (> 10)
        rectangles.add(new Rectangle(0, 0, 5, 5));   // Perimeter = 2*(5+5) = 20
        rectangles.add(new Rectangle(10, 10, 8, 3)); // Perimeter = 2*(8+3) = 22
        rectangles.add(new Rectangle(3, 3, 10, 2));  // Perimeter = 2*(10+2) = 24
        rectangles.add(new Rectangle(1, 1, 6, 4));   // Perimeter = 2*(6+4) = 20
        rectangles.add(new Rectangle(5, 5, 3, 7));   // Perimeter = 2*(3+7) = 20
        rectangles.add(new Rectangle(0, 0, 12, 8));  // Perimeter = 2*(12+8) = 40

        // Create filter
        Filter bigRectFilter = new BigRectangleFilter();

        System.out.println("All Rectangles:");
        System.out.println("=" + "=".repeat(70));
        for (int i = 0; i < rectangles.size(); i++) {
            Rectangle rect = rectangles.get(i);
            double perimeter = 2 * (rect.getWidth() + rect.getHeight());
            System.out.printf("Rectangle %2d: x=%2.0f, y=%2.0f, width=%2.0f, height=%2.0f | Perimeter = %.1f%n",
                    i + 1, rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight(), perimeter);
        }

        System.out.println("\n" + "=" + "=".repeat(70));
        System.out.println("Rectangles with BIG perimeters (perimeter > 10):");
        System.out.println("=" + "=".repeat(70));

        int count = 0;
        for (int i = 0; i < rectangles.size(); i++) {
            Rectangle rect = rectangles.get(i);
            if (bigRectFilter.accept(rect)) {
                double perimeter = 2 * (rect.getWidth() + rect.getHeight());
                System.out.printf("Rectangle %2d: x=%2.0f, y=%2.0f, width=%2.0f, height=%2.0f | Perimeter = %.1f%n",
                        i + 1, rect.getX(), rect.getY(), rect.getWidth(), rect.getHeight(), perimeter);
                count++;
            }
        }

        System.out.println("=" + "=".repeat(70));
        System.out.println("Total rectangles: " + rectangles.size());
        System.out.println("Big rectangles (perimeter > 10): " + count);
        System.out.println("Small rectangles (perimeter <= 10): " + (rectangles.size() - count));
    }
}
