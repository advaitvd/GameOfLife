public class Main {
    public static void main(String[] args) throws Exception{
        int generations = 10;
        WorldGrid grid = new WorldGrid();

        System.out.println("STARTING NEW GAME");
        System.out.println("********************************************************************************");
        System.out.println("STARTING STATE");
        System.out.println("********************************************************************************");
        grid.printWorld();
        System.out.println("********************************************************************************");

        for(int i = 0; i < generations; i++){
            grid.step();
            System.out.println("********************************************************************************");
            System.out.println("GENERATION " + (i + 1));
            System.out.println("********************************************************************************");
            grid.printWorld();
        }
    }
}
