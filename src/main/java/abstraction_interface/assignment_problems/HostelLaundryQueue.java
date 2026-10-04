package abstraction_interface.assignment_problems;

public class HostelLaundryQueue {

    public static WashCycle startWash(
            Student student,
            WashingMachine machine,
            WashType washType) {

        if (!machine.isAvailable()) {
            System.out.println(
                    "Machine " + machine.getMachineId()
                            + " is currently busy."
            );
            return null;
        }

        machine.startMachine();

        WashCycle cycle =
                new WashCycle(
                        student,
                        machine,
                        washType
                );

        System.out.printf(
                "%s wash started on %s for %s (%d min).%n",
                washType.getName(),
                machine.getMachineId(),
                student.getName(),
                washType.getDuration()
        );

        System.out.printf(
                "Charge: ₹%.2f%n",
                washType.getCharge()
        );

        return cycle;
    }

    public static void completeWash(WashCycle cycle) {
        WashingMachine machine = cycle.getMachine();

        machine.completeCycle();

        System.out.println(
                machine.getMachineId()
                        + " cycle completed."
        );

        System.out.println(
                machine.getMachineId()
                        + " is now free."
        );
    }

    public static void main(String[] args) {

        Student asha = new Student("Asha");
        Student ravi = new Student("Ravi");
        Student neha = new Student("Neha");

        WashingMachine m1 =
                new WashingMachine("M1");

        WashingMachine m2 =
                new WashingMachine("M2");

        WashCycle cycle1 =
                startWash(
                        asha,
                        m1,
                        new QuickWash()
                );

        startWash(
                ravi,
                m1,
                new HeavyWash()
        );

        WashCycle cycle2 =
                startWash(
                        ravi,
                        m2,
                        new HeavyWash()
                );

        completeWash(cycle1);

        startWash(
                neha,
                m1,
                new NormalWash()
        );
    }
}