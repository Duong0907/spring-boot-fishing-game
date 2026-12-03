package com.duong.fishing.cast;

import com.duong.fishing.cast.dto.CastResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v{version}/cast", version = "1.0+")
@AllArgsConstructor
public class CastController {

    private final CastService castService;

    @PostMapping
    public ResponseEntity<CastResponse> cast(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(castService.cast(userDetails.getUsername()));
    }
}
