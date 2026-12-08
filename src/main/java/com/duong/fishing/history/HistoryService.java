package com.duong.fishing.history;

import com.duong.fishing.history.dto.HistoryResponse;
import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.shop.CatchRecord;
import com.duong.fishing.shop.CatchRecordRepository;
import com.duong.fishing.user.User;
import com.duong.fishing.user.UserRepository;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class HistoryService {

    private final UserRepository userRepository;
    private final CatchRecordRepository catchRecordRepository;

    @Transactional(readOnly = true)
    public HistoryResponse getHistory(String username) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        List<CatchRecord> items = catchRecordRepository.findByUserIdOrderByCaughtAtDesc(user.getId());
        return HistoryResponse.from(items);
    }
}
