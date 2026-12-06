package com.diumi.backend.ai.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

@Schema(description = "AI 음성 연결 시작 요청")
public record StartAiConnectionRequest(
        @Schema(description = "현재 단계 ID", example = "14")
        @NotNull @Positive Long stepId,
        @Schema(description = "현재 화면 코드. AI가 화면에 맞는 안내 규칙과 버튼 정보를 선택할 때 사용하며 생략 가능. "
                + "패스트푸드 추가 화면은 FASTFOOD_MENU_BURGER, FASTFOOD_OPTION_FRIES 등, "
                + "카페 추가 화면은 CAFE_MENU_DECAF, CAFE_OPTION_ICE_ONLY, CAFE_PAID_OPTION_NEW 등의 코드를 사용",
                example = "FASTFOOD_MENU_BURGER")
        @Pattern(regexp = "^[A-Z][A-Z0-9_]*$") String screenCode
) {
}
