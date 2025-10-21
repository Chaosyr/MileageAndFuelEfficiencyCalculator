import java.util.Scanner;

/**
 * Purpose: Fetch the Mileage and Fuel Efficiency from Inputted Data.
 *
 * @ author SaxbyMod
 * @ version 1.0.0 - Date 10/02/2025
 */

public class Main {
    // Define a Reader
    public static Scanner Reader = new Scanner(System.in);

    // Simple Function for reading Console Input
    public static String readInputStr () {
        return Reader.nextLine();
    }

    // Get The Cars Mileage
    public static float GetMileage (float milesDriven, float gasolineDrained, String carType) {
        if (carType.equals("Traditional") || carType.equals("Hybrid")) {
            return (milesDriven/gasolineDrained);
        } else if (carType.equals("Electric")) {
            return 0.0f;
        }
        return 0.0f;
    }

    // Get The FuelEfficiency from the Mileage and CarType
    public static String GetFuelEfficency(float Mileage, String carType) {
        String Efficiency = "";
        // Electric
        if (carType.equals("Electric"))
            Efficiency = "Electrical Efficiency";
        // Hybrid
        else if (carType.equals("Hybrid")) {
            if (Mileage >= 40)
                Efficiency = "Excellent";
            else if (Mileage > 30)
                Efficiency = "Good";
            else if (Mileage > 20)
                Efficiency = "Average";
            else if (Mileage > 10)
                Efficiency = "Fair";
            else if (Mileage > 0)
                Efficiency = "Poor";
            // The Hybrid Efficiency Check
            if (Efficiency.equals("Good")) {
                Efficiency = "Hybrid Efficiency";
            }
        }
        // Traditional
        else if (carType.equals("Traditional")) {
            if (Mileage >= 40)
                Efficiency = "Excellent";
            else if (Mileage > 30)
                Efficiency = "Good";
            else if (Mileage > 20)
                Efficiency = "Average";
            else if (Mileage > 10)
                Efficiency = "Fair";
            else if (Mileage > 0)
                Efficiency = "Poor";
        }
        return Efficiency;
    }

    // Round to One Decimal
    public static float ConvertToOneDecimal(float Num) {
        return Math.round(Num*10)/10.0f;
    }

    public static void main() {
        // Get The Name
        System.out.println("What would you like to call this Trip?");
        String TripName = readInputStr();
        // Get The Miles
        System.out.println("How many miles have you drove thus far?");
        String MilesTraveled = readInputStr()+"f";
        float milesDriven = Float.parseFloat(MilesTraveled);
        // Get The Gas
        System.out.println("How much gasoline have you utilized thus far?");
        String GasolineUtilized = readInputStr();
        float gasolineDrained = Float.parseFloat(GasolineUtilized);
        // Get The CarType
        System.out.println("What kind of vehicle do you have?\nOptions are; \n* [1] Traditional\n* [2] Electric\n* [3] Hybrid");
        String CarGiven = readInputStr();
        // Get the proper CarType
        if (CarGiven.toLowerCase().equals("1") || CarGiven.toLowerCase().equals("traditional")) {
            CarGiven = "Traditional";
        } else if (CarGiven.toLowerCase().equals("2") || CarGiven.toLowerCase().equals("electric")) {
            CarGiven = "Electric";
        } else if (CarGiven.toLowerCase().equals("3") || CarGiven.toLowerCase().equals("hybrid")) {
            CarGiven = "Hybrid";
        }
        // Get The Mileage
        float Mileage;
        Mileage = GetMileage(milesDriven, gasolineDrained, CarGiven);
        // Get The Efficiency
        String Efficiency = GetFuelEfficency(Mileage, CarGiven);
        // OUTPUT!!
        String builtString = STR."""
        Trip; \{TripName}
        Miles Traveled; \{milesDriven}
        Gasoline Drained; \{gasolineDrained}
        Mileage; \{ConvertToOneDecimal(Mileage)}
        Fuel Efficiency; \{Efficiency}
        """;
        System.out.println(builtString);
    }
}
