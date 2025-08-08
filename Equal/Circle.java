package Equal;

class Circle {
    double radius;

    public boolean equals(Object circle) {
        return this.radius == ((Circle)circle).radius;
    }
}
