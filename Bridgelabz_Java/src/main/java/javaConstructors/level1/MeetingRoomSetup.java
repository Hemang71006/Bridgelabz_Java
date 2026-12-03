package javaConstructors.level1;

/**
 * Problem 9 (GCR — Java Constructors Level 1 Assignment)
 * Set up a meeting room using constructors with optional
 * seat count and projector settings.
 *
 * Author : Hemang
 * Date : 29-09-2026
 */

public class MeetingRoomSetup {

    private String roomName;
    private int seatCount;
    private boolean hasProjector;

    // Provide a basic room setup when only its name is known.
    public MeetingRoomSetup(String roomName) {
        this(roomName, 10);
    }

    // Chain to the complete constructor with a default projector setting.
    public MeetingRoomSetup(String roomName, int seatCount) {
        this(roomName, seatCount, false);
    }

    // Initialize every room property in one place.
    public MeetingRoomSetup(String roomName, int seatCount,
                            boolean hasProjector) {
        this.roomName = roomName;
        this.seatCount = seatCount;
        this.hasProjector = hasProjector;
    }

    public void displaySetup() {
        System.out.println("Room: " + roomName);
        System.out.println("Seats: " + seatCount);
        System.out.println("Projector: " + hasProjector);
    }

    public static void main(String[] args) {
        // Choose different levels of detail when constructing rooms.
        MeetingRoomSetup smallRoom = new MeetingRoomSetup("Huddle Room");
        MeetingRoomSetup largeRoom =
                new MeetingRoomSetup("Conference Room", 24, true);

        smallRoom.displaySetup();
        largeRoom.displaySetup();
    }
}
