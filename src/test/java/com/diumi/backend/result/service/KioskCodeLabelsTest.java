package com.diumi.backend.result.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class KioskCodeLabelsTest {

    @Test
    void translatesAdditionalFastFoodMenuCodes() {
        assertThat(KioskCodeLabels.label("MENU_SHRIMP_BURGER")).isEqualTo("리아 새우");
        assertThat(KioskCodeLabels.label("MENU_FRIED_BONELESS_CHICKEN"))
                .isEqualTo("후라이드 순살치킨");
        assertThat(KioskCodeLabels.label("SIDE_SEASONED_FRIES")).isEqualTo("양념감자");
        assertThat(KioskCodeLabels.label("DRINK_ORANGE_JUICE")).isEqualTo("오렌지주스");
        assertThat(KioskCodeLabels.label("DESSERT_SOFT_CONE")).isEqualTo("소프트콘");
    }
}
