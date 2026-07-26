package com.sang.homestay.repository;

import com.sang.homestay.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FavoriteRepository extends JpaRepository<Favorite, Favorite.FavoriteId> {
    List<Favorite> findByUserId(Long userId);
    Optional<Favorite> findByUserIdAndHomestayId(Long userId, Long homestayId);
    Boolean existsByUserIdAndHomestayId(Long userId, Long homestayId);
    void deleteByUserIdAndHomestayId(Long userId, Long homestayId);
}
