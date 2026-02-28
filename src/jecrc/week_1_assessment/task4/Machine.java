package jecrc.week_1_assessment.task4;

public class Machine {

    private static int machineCount;

    private int machineId;
    private String machineType;

    static {
        System.out.println("Factory Monitoring System Started");
    }

    {
        System.out.println("Machine Object Created");
    }

    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;
    }

    public void display() {
        System.out.println(machineId + " " + machineType);
    }

    public static int getMachineCount() {
        return machineCount;
    }
}
