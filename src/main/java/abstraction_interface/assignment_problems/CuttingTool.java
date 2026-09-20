package abstraction_interface.assignment_problems;

public class CuttingTool extends GardenTool {
    @Override
    public String use() {
        return super.use() + ", blade sharpened first";
    }
}