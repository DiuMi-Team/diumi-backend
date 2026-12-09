package com.diumi.backend.result.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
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

    @Test
    void translatesMenuCodeTableFastFoodCodes() {
        assertThat(KioskCodeLabels.label("MENU_WING")).isEqualTo("윙");
        assertThat(KioskCodeLabels.label("MENU_FILLET")).isEqualTo("휠레");
        assertThat(KioskCodeLabels.label("MENU_SEASONED_FRIES")).isEqualTo("양념감자");
        assertThat(KioskCodeLabels.label("MENU_ZERO_COLA")).isEqualTo("제로콜라");
        assertThat(KioskCodeLabels.label("MENU_SUNDAE_PLAIN")).isEqualTo("선데이");
        assertThat(KioskCodeLabels.label("PIECE_2")).isEqualTo("2조각");
        assertThat(KioskCodeLabels.label("SAUCE_SWEET_SOUR")).isEqualTo("스위트앤사워");
        assertThat(KioskCodeLabels.label("SIZE_R")).isEqualTo("R 사이즈");
    }

    @Test
    void translatesAdditionalCafeMenuAndOptionCodes() {
        assertThat(KioskCodeLabels.label("MENU_BLACK_SESAME_LATTE")).isEqualTo("흑임자 라떼");
        assertThat(KioskCodeLabels.label("MENU_DECAF_AMERICANO")).isEqualTo("디카페인 아메리카노");
        assertThat(KioskCodeLabels.label("MENU_LEMONADE")).isEqualTo("레몬에이드");
        assertThat(KioskCodeLabels.label("MENU_YUJA_TEA")).isEqualTo("유자차");
        assertThat(KioskCodeLabels.label("SHOT_DECAF_ADD")).isEqualTo("디카페인 샷 추가");
        assertThat(KioskCodeLabels.label("SWEET_LESS")).isEqualTo("덜 달게");
        assertThat(KioskCodeLabels.label("STRAW_NO")).isEqualTo("빨대 없음");
    }

    /** V17 카페 화면 시드의 메뉴·옵션 버튼 코드는 결과 화면에서 모두 한국어로 보여야 한다. */
    @Test
    void everyCafeMenuAndOptionCodeInV17HasKoreanLabel() throws Exception {
        String sql;
        try (InputStream in = getClass().getResourceAsStream(
                "/db/migration/V17__seed_cafe_additional_menu_screens.sql")) {
            assertThat(in).isNotNull();
            sql = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        Matcher matcher = Pattern.compile(
                "'((?:MENU|SHOT|SYRUP|WHIPPED|TOPPING|LEMON|HONEY|SPARKLING|ICE|STRENGTH|SWEET|STRAW|TEMP|SIZE)_[A-Z0-9_]+)'").matcher(sql);
        Set<String> codes = new LinkedHashSet<>();
        while (matcher.find()) {
            codes.add(matcher.group(1));
        }

        assertThat(codes).hasSizeGreaterThan(30);
        assertThat(codes).allSatisfy(code -> assertThat(KioskCodeLabels.label(code))
                .as(code)
                .isNotEqualTo(code));
    }
}
