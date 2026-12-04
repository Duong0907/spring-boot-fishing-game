package com.duong.fishing.cast;

import com.duong.fishing.bait.Bait;
import com.duong.fishing.cast.dto.CastResponse;
import com.duong.fishing.cast.strategy.CastStrategyResolver;
import com.duong.fishing.cast.type.CastOutcome;
import com.duong.fishing.cast.type.CastResult;
import com.duong.fishing.shared.exception.ApiException;
import com.duong.fishing.user.User;
import com.duong.fishing.user.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class CastService {

    private final CastStrategyResolver castStrategyResolver;
    private final UserRepository userRepository;
    private final CastAttemptRepository castAttemptRepository;

    @Transactional
    public CastResponse cast(String userName) {
        User user = userRepository
            .findByUsername(userName)
            .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        Bait bait = user.getEquippedBait();
        int reduction = bait != null ? bait.getMissReductionPercent() : 0;

        CastOutcome outcome = castStrategyResolver.resolve().roll(reduction);

        return switch (outcome) {
            case CastOutcome.Miss ignored -> {
                recordAttempt(user, CastResult.MISS);
                yield CastResponse.miss();
            }
            case CastOutcome.Caught caught -> {
                recordAttempt(user, CastResult.CAUGHT);
                yield CastResponse.caught(caught.species(), caught.weight());
            }
        };
    }

    private void recordAttempt(User user, CastResult result) {
        CastAttempt attempt = new CastAttempt();
        attempt.setUser(user);
        attempt.setResult(result);
        attempt.setBait(user.getEquippedBait());
        castAttemptRepository.save(attempt);
    }
}
