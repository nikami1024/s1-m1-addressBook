public class Main {
    public static void main(String[] args) {
        City miami = new City("Miami", "Francis Suarez");
        City columbus = new City("Columbus", "Michael B. Coleman");
        Building house1 = new Building("2250 S Bayshore Dr", miami, "FL", 33133, "USA");

        System.out.println("Cities with major names:");
        System.out.println(miami.toString());
        System.out.println(columbus.toString());

        System.out.println("\nFull house address:");
        System.out.println(house1.getFullAddress());

        System.out.println("\nElections of new mayors...");
        miami.setNewMajor("Eileen Higgins");
        columbus.setNewMajor("Andrew Ginther");

        System.out.println("\nCities with new major names:");
        System.out.println(miami.toString());
        System.out.println(columbus.toString());

        System.out.println("\nFull house address after elections:");
        System.out.println(house1.getFullAddress());
        System.out.println("(still unchanged major name)");

        System.out.println("\nAre the Miami city object and the house1 city object different objects?");
        System.out.println(miami.hashCode()!=house1.getCityObject().hashCode()?"TRUE":"FALSE");
    }
}