package com.sang.homestay.service;

import com.sang.homestay.entity.Homestay;
import java.util.List;

public interface FavoriteService {
    void toggleFavorite(String username, Long homestayId);
    boolean isFavorite(String username, Long homestayId);
    List<Homestay> getUserFavorites(String username);
}
