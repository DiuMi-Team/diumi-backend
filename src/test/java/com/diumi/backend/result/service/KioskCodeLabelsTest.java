package com.diumi.backend.result.service;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class KioskCodeLabelsTest {

    @Test
    void translatesAdditionalFastFoodMenuCodes() {
        assertThat(KioskCodeLabels.label("MENU_SHRIMP_BURGER")).isEqualTo("새우버거");
        assertThat(KioskCodeLabels.label("MENU_FRIED_BONELESS_CHICKEN"))
                .isEqualTo("순살치킨");
        assertThat(KioskCodeLabels.label("SIDE_SEASONED_FRIES")).isEqualTo("양념감자");
        assertThat(KioskCodeLabels.label("DRINK_ORANGE_JUICE")).isEqualTo("오렌지주스");
        assertThat(KioskCodeLabels.label("DESSERT_SOFT_CONE")).isEqualTo("소프트콘");
        assertThat(KioskCodeLabels.label("MENU_FIRE_WING")).isEqualTo("윙 2조각");
        assertThat(KioskCodeLabels.label("DESSERT_TORNADO_CHOCO_COOKIE"))
                .isEqualTo("쿠키 선데이");
    }
}
