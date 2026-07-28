package com.sang.homestay.repository;

import com.sang.homestay.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHomestayIdAndAvailableTrue(Long homestayId);

    @Query("SELECT COUNT(b) > 0 FROM Booking b JOIN b.details d WHERE d.room.id = :roomId AND b.status IN ('CONFIRMED', 'CHECKED_IN', 'PENDING') AND :today >= b.checkInDate AND :today < b.checkOutDate")
    boolean isRoomOccupiedToday(@Param("roomId") Long roomId, @Param("today") LocalDate today);

    @Query("SELECT COUNT(DISTINCT d.room.id) FROM Booking b JOIN b.details d WHERE b.status IN ('CONFIRMED', 'CHECKED_IN', 'PENDING') AND :today >= b.checkInDate AND :today < b.checkOutDate")
    Long countOccupiedRoomsToday(@Param("today") LocalDate today);
}
