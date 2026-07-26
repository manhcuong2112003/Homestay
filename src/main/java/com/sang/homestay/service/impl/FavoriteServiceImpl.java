package com.sang.homestay.service.impl;

import com.sang.homestay.entity.Favorite;
import com.sang.homestay.entity.Homestay;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.FavoriteRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.FavoriteService;
import com.sang.homestay.service.HomestayService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final HomestayService homestayService;

    @Override
    @Transactional
    public void toggleFavorite(String username, Long homestayId) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng: " + username));
        if (favoriteRepository.existsByUserIdAndHomestayId(user.getId(), homestayId)) {
            favoriteRepository.deleteByUserIdAndHomestayId(user.getId(), homestayId);
        } else {
            Favorite favorite = Favorite.builder()
                    .userId(user.getId())
                    .homestayId(homestayId)
                    .build();
            favoriteRepository.save(favorite);
        }
    }

    @Override
    public boolean isFavorite(String username, Long homestayId) {
        if (username == null) return false;
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return false;
        return favoriteRepository.existsByUserIdAndHomestayId(user.getId(), homestayId);
    }

    @Override
    public List<Homestay> getUserFavorites(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng: " + username));
        List<Favorite> favorites = favoriteRepository.findByUserId(user.getId());
        return favorites.stream()
                .map(fav -> homestayService.getHomestayById(fav.getHomestayId()))
                .collect(Collectors.toList());
    }
}
