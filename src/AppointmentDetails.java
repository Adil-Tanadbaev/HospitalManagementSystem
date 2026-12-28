public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date) ? date.trim() : "Not set";
        this.time = isValidText(time) ? time.trim() : "Not set";
        this.room = isValidText(room) ? room.trim() : "Not set";
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }

    public void displayInfo() {
        System.out.println("   Date: " + date + " | Time: " + time + " | Room: " + room);
    }

    @Override
    public String toString() {
        return "AppointmentDetails{date='" + date + "', time='" + time + "', room='" + room + "'}";
    }
}
