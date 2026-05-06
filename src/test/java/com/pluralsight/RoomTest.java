package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    @Test
    public void checkIn_AvailableRoom_OccupiedAndDirty() {
        // Arrange
        Room roomTest = new Room(2, 300);

        // Act
        roomTest.checkIn();

        // Assert
        assertTrue(roomTest.isOccupied());
        assertTrue(roomTest.isDirty());
    }

    @Test
    public void checkout_RoomOccupied_NotOccupied() {
        // Arrange
        Room checkOut = new Room(2, 300);
        checkOut.checkIn();

        // Act
        checkOut.checkout();

        // Assert
        assertFalse(checkOut.isOccupied());
    }

    @Test
    public void cleanRoom_CleanRoom_RoomIsClean() {
        Room cleanRoom = new Room(2, 300);
        cleanRoom.checkIn();
        cleanRoom.checkout();

        // Act
        cleanRoom.cleanRoom();

        // Assert
        assertFalse(cleanRoom.isDirty());
    }
}