package com.duong.fishing.shop;

import com.duong.fishing.cast.CastAttempt;
import com.duong.fishing.setting.SettingService;
import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.shared.util.NumberParser;
import com.duong.fishing.shop.dto.BasketResponse;
import com.duong.fishing.species.FishSpecies;
import com.duong.fishing.user.User;
import com.duong.fishing.user.UserRepository;
import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class BasketService {

    private static final String BASKET_LIMIT_SETTING_KEY = "basket_limit";
    private static final int DEFAULT_BASKET_LIMIT = 20;

    private final CatchRecordRepository catchRecordRepository;
    private final UserRepository userRepository;
    private final SettingService settingService;

    @Transactional(readOnly = true)
    public BasketResponse getBasket(String username) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        List<CatchRecord> items = catchRecordRepository.findByUserIdAndStatusOrderByCaughtAtDesc(
            user.getId(),
            CatchRecordStatus.IN_BASKET
        );
        return BasketResponse.from(items, user.getBasketCount(), getBasketLimitSetting());
    }

    @Transactional
    public CatchRecordStatus recordCatch(
        User user,
        FishSpecies species,
        BigDecimal weight,
        CastAttempt attempt,
        long price
    ) {
        boolean full = user.getBasketCount() >= getBasketLimitSetting();
        CatchRecordStatus status = full ? CatchRecordStatus.RELEASED : CatchRecordStatus.IN_BASKET;

        CatchRecord catchRecord = new CatchRecord();
        catchRecord.setUser(user);
        catchRecord.setCastAttempt(attempt);
        catchRecord.setSpecies(species);
        catchRecord.setWeight(weight);
        catchRecord.setSalePrice(status == CatchRecordStatus.IN_BASKET ? price : 0L);
        catchRecord.setStatus(status);

        if (status == CatchRecordStatus.IN_BASKET) {
            user.setBasketCount(user.getBasketCount() + 1);
        }

        catchRecordRepository.save(catchRecord);
        return status;
    }

    private int getBasketLimitSetting() {
        return settingService
            .getValueFromKey(BASKET_LIMIT_SETTING_KEY)
            .flatMap(NumberParser::parseInt)
            .orElse(DEFAULT_BASKET_LIMIT);
    }
}
