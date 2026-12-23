public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date) ? date.trim() : "TBD";
        this.time = isValidText(time) ? time.trim() : "TBD";
        this.room = isValidText(room) ? room.trim() : "Unassigned";
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    public String getDate() {
        return date;
    }

    public boolean setDate(String date) {
        if (!isValidText(date)) {
            return false;
        }
        this.date = date.trim();
        return true;
    }

    public String getTime() {
        return time;
    }

    public boolean setTime(String time) {
        if (!isValidText(time)) {
            return false;
        }
        this.time = time.trim();
        return true;
    }

    public String getRoom() {
        return room;
    }

    public boolean setRoom(String room) {
        if (!isValidText(room)) {
            return false;
        }
        this.room = room.trim();
        return true;
    }

    @Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
