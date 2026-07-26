package com.sang.homestay.repository;

import com.sang.homestay.entity.Homestay;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface HomestayRepository extends JpaRepository<Homestay, Long> {
    Optional<Homestay> findBySlug(String slug);
    List<Homestay> findTop4ByActiveTrueOrderByRatingAvgDesc();
    
    @Query("SELECT DISTINCT h FROM Homestay h LEFT JOIN h.rooms r WHERE h.active = true " +
           "AND (:keyword IS NULL OR :keyword = '' OR LOWER(h.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(h.city) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(h.address) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:city IS NULL OR :city = '' OR LOWER(h.city) = LOWER(:city)) " +
           "AND (:roomTypeId IS NULL OR r.roomType.id = :roomTypeId) " +
           "AND (:minPrice IS NULL OR r.pricePerNight >= :minPrice) " +
           "AND (:maxPrice IS NULL OR r.pricePerNight <= :maxPrice)")
    Page<Homestay> searchHomestaysFiltered(@Param("keyword") String keyword,
                                           @Param("city") String city,
                                           @Param("roomTypeId") Long roomTypeId,
                                           @Param("minPrice") BigDecimal minPrice,
                                           @Param("maxPrice") BigDecimal maxPrice,
                                           Pageable pageable);
}
