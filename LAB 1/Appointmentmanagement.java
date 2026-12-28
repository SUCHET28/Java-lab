class Appointment {
    String customerName;
    String date;
    String time;
    String serviceType;

    Appointment(String name, String date,
                String time, String service) {
        customerName = name;
        this.date = date;
        this.time = time;
        serviceType = service;
    }

    void display() {
        System.out.println(customerName + "\t"
                + date + "\t"
                + time + "\t"
                + serviceType);
    }

    public static void main(String[] args) {

        Appointment a1 = new Appointment(
                "Arun", "28-12-2026", "10:00 AM", "Haircut");

        Appointment a2 = new Appointment(
                "Priya", "28-12-2026", "11:00 AM", "Facial");

        Appointment a3 = new Appointment(
                "Rahul", "28-12-2026", "12:00 PM", "Massage");

        Appointment[] appointments = {a1, a2, a3};

        System.out.println("DAILY APPOINTMENT SCHEDULE");

        System.out.println("Customer\tDate\t\tTime\t\tService");

        for (Appointment a : appointments) {
            a.display();
        }
    }
}