public class FactoryPatternDemo {
    public static void main(String[] args) {
        // 1. Hire/create the factory worker
        BuildingFactory buildingFactory = new BuildingFactory();

        // 2. Ask the factory for a "HUT"
        Building b1 = buildingFactory.getBuilding("HUT");
        b1.build();

        // 3. Ask the factory for a "HOME"
        Building b2 = buildingFactory.getBuilding("HOME");
        b2.build();

        // 4. Ask the factory for a "HOUSE"
        Building b3 = buildingFactory.getBuilding("HOUSE");
        b3.build();
    }
}