public class Main {

    public static void main(String[] args) {

        Package<String> p1 = new Package<>("A1", "Docs", Package.Type.EXPRESS, 1);
        Package<String> p2 = new Package<>("B2", "Glass", Package.Type.FRAGILE, 3);
        Package<String> p3 = new Package<>("C3", "Clothes", Package.Type.STANDARD, 2);

        // INVENTARIO
        InventoryMap inventory = new InventoryMap(10);
        inventory.put(p1.getId(), p1);
        inventory.put(p2.getId(), p2);
        inventory.put(p3.getId(), p3);

        System.out.println("Buscar paquete B2:");
        System.out.println(inventory.get("B2"));

        // RUTAS
        RouteManager<Package<?>> route = new RouteManager<>();
        route.add(p1);
        route.add(p2);
        route.add(p3);

        // ORDENAMIENTO
        Package<?>[] packages = {p1, p2, p3};
        PrioritySorter.insertionSort(packages);

        System.out.println("\nOrdenados por prioridad:");
        for (Package<?> p : packages)
            System.out.println(p);
    }
}
