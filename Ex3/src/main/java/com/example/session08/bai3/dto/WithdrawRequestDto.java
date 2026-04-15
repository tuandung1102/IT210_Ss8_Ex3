package com.example.session08.bai3.dto;

import com.example.session08.bai3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút phải lớn hơn hoặc bằng 50.000 VNĐ")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public WithdrawRequestDto() {
    }

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}