package com.duong.fishing.history;

import com.duong.fishing.history.dto.HistoryResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v{version}/history", version = "1.0+")
@AllArgsConstructor
public class HistoryController {

    private final HistoryService historyService;

    @GetMapping
    public ResponseEntity<HistoryResponse> getHistory(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(historyService.getHistory(userDetails.getUsername()));
    }
}
