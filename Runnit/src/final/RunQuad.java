import java.util.Scanner;

class Quadrilateral {
    public void showDescription() {
        System.out.println("- is quadrilateral");
    }
}

class Parallelogram extends Quadrilateral {
    public void showDescription() {
        System.out.println("- has 2 pairs of parallel sides");
        super.showDescription();
    }
}

class Rectangle extends Parallelogram {
    public void showDescription() {
        System.out.println("- has 4 right angles");
        super.showDescription();
    }
}

class Square extends Rectangle {
    public void showDescription() {
        System.out.println("- has 4 equal sides");
        super.showDescription();
    }
}

class Rhombus extends Parallelogram {
    public void showDescription() {
        System.out.println("- has 4 congruent sides");
        super.showDescription();
    }
}

class Trapezoid extends Quadrilateral {
    public void showDescription() {
        System.out.println("- has 1 pair of parallel sides");
        super.showDescription();
    }
}

public class RunQuad {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Select from the following:");
        System.out.println("R - Rectangle");
        System.out.println("S - Square");
        System.out.println("P - Parallelogram");
        System.out.println("H - Rhombus");
        System.out.println("T - Trapezoid");

        char choice = input.next().toUpperCase().charAt(0);

        switch (choice) {
            case 'R':
                System.out.println("\nA rectangle:");
                new Rectangle().showDescription();
                break;

            case 'S':
                System.out.println("\nA square:");
                new Square().showDescription();
                break;

            case 'P':
                System.out.println("\nA parallelogram:");
                new Parallelogram().showDescription();
                break;

            case 'H':
                System.out.println("\nA rhombus:");
                new Rhombus().showDescription();
                break;

            case 'T':
                System.out.println("\nA trapezoid:");
                new Trapezoid().showDescription();
                break;

            default:
                System.out.println("Invalid choice!");
        }

        input.close();
    }
}