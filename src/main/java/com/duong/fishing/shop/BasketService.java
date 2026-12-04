package com.duong.fishing.shop;

import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.shop.dto.BasketResponse;
import com.duong.fishing.user.User;
import com.duong.fishing.user.UserRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class BasketService {

    private final BasketRepository basketRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public BasketResponse getBasket(String username) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        List<BasketItem> items = basketRepository.findByUserIdAndStatusOrderByCaughtAtDesc(
            user.getId(),
            BasketItemStatus.IN_BASKET
        );
        return BasketResponse.from(items);
    }
}
