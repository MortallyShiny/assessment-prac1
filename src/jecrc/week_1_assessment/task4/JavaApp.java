package jecrc.week_1_assessment.task4;

public class JavaApp {

    public void run() {

        Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        m1.display();
        m2.display();

        System.out.println("Total Machines: " + Machine.getMachineCount());
    }
}
