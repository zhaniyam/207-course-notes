/**
 * Class for creation of rectangles.
 */
public class Rectangle {
  public double width;
  public double height;

  /**
  * Initiates the Rectangle.
  *
  * @param width of Rectangle
  * @param height of Rectangle
  */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
  * Finds the area.
  *
  * @return double the area of the rectangle
  */
  public double area() {
    return this.width * this.height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor to scale it up
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if larger.
   *
   * @param other the rectangle
   * @return boolean if the given rectangle is larger or not
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
