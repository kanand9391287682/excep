import java.util.Scanner;

class CarStopped extends Exception {
    CarStopped(String message) {
        super(message);
    }
}

class CarPuncture extends Exception {
    CarPuncture(String message) {
        super(message);
    }
}

class CarHeat extends Exception {
    CarHeat(String message) {
        super(message);
    }
}

public class program2 {

    static void stop(String s) throws CarStopped {
        if (s.equals("stop")) {
            throw new CarStopped("Car is stopped");
        } else {
            System.out.println("Car not stalled");
        }
    }

    static void puncture(String s) throws CarPuncture {
        if (s.equals("puncture")) {
            throw new CarPuncture("Car is Punctured");
        } else {
            System.out.println("Car not punctured");
        }
    }

    static void carHeat(int temp) throws CarHeat {
        if (temp > 50) {
            throw new CarHeat("Car is heated more than 50 degrees");
        } else {
            System.out.println("Car not stalled");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        try {
            stop(input);
        } catch (CarStopped e) {
            System.out.println("CarStopped: " + e.getMessage());
        }

        try {
            puncture(input);
        } catch (CarPuncture e) {
            System.out.println("CarPuncture: " + e.getMessage());
        }
    }
}