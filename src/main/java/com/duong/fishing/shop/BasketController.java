package com.duong.fishing.shop;

import com.duong.fishing.shop.dto.BasketResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v{version}/basket", version = "1.0+")
@AllArgsConstructor
public class BasketController {

    private final BasketService basketService;

    @GetMapping
    public ResponseEntity<BasketResponse> getBasket(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(basketService.getBasket(userDetails.getUsername()));
    }
}
