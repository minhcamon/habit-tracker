package com.habitbet.api.dto.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;

public record HabitCreateRequest(
        @NotBlank(message = "Tiêu đề không được để trống")
        String title,

        @NotBlank(message = "Lý do cốt lõi (whyLayer) không được để trống")
        String whyLayer,

        @NotBlank(message = "Mục tiêu (targetMetric) không được để trống")
        String targetMetric,

        boolean isBetMode,

        Integer wagerAmount
) {
    @AssertTrue(message = "Tiền cược (wagerAmount) bắt buộc phải lớn hơn 0 khi bật chế độ Bet Mode")
    public boolean isValidWagerAmount() {
        if (isBetMode) {
            return wagerAmount != null && wagerAmount > 0;
        }
        return true;
    }
}
