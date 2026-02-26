package btvn;

import java.util.LinkedList;

public class Gioi2 {
    private LinkedList<String> waitingList = new LinkedList<>();

    public void patientCheckIn(String name) {
        waitingList.addLast(name);
    }

    public void emergencyCheckIn(String name) {
        waitingList.addFirst(name);
    }

    public void treatPatient() {
        if (waitingList.isEmpty()) {
            System.out.println("Không có bệnh nhân nào đang chờ.");
            return;
        }

        String name = waitingList.removeFirst();

        if (name.equals("C")) {
            System.out.println("Đang cấp cứu: " + name);
        } else {
            System.out.println("Đang khám: " + name);
        }
    }

    public static void main(String[] args) {
        Gioi2 er = new Gioi2();

        er.patientCheckIn("A");
        er.patientCheckIn("B");
        er.emergencyCheckIn("C");

        er.treatPatient();
        er.treatPatient();
        er.treatPatient();
    }
}
