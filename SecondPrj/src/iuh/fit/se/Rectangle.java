package iuh.fit.se;

public class Rectangle {
    private double lenght;
    private double width;

     public Rectangle(double lenght,double width){
        setLenght(lenght);
        setwidth(width);

     }
     public double getlenght(){
        return lenght;
     }
     public void setLenght(double lenght){
        if(lenght < 0){
            throw new IllegalArgumentException("Length must be greater than 0");

        }
        this.lenght=lenght;
     }
     public double getwidth(){
        return width;
     }
     public void setwidth(double width){
        if(width <= 0){
            throw new IllegalArgumentException("Width must be greater than 0");
        }
        this.width=width;
     }
     public double getArea(){return lenght*width;}
     public double getPerimeter(){return 2*(lenght + width);}
     public String toString(){
        return "Rectangle[length=" + lenght + ", width=" + width +
               ", area=" + getArea() + ", perimeter=" + getPerimeter() + "]";
     }
}
