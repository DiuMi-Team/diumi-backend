package com.diumi.backend.result.service;

import java.util.Map;

/**
 * 키오스크 버튼 코드를 결과 화면에 보여 줄 한국어 이름으로 바꾼다.
 * 목록에 없는 코드는 코드 그대로 보여 준다.
 */
final class KioskCodeLabels {
    private static final Map<String, String> LABELS = Map.ofEntries(
            Map.entry("ORDER_EAT_IN", "매장 식사"),
            Map.entry("ORDER_TAKE_OUT", "포장"),
            Map.entry("MENU_AMERICANO", "아메리카노"),
            Map.entry("MENU_CAFE_LATTE", "카페라떼"),
            Map.entry("MENU_CAFE_MOCHA", "카페모카"),
            Map.entry("MENU_COLD_BREW", "콜드브루"),
            Map.entry("MENU_BLACK_SESAME_LATTE", "흑임자 라떼"),
            Map.entry("MENU_VANILLA_COLD_BREW", "바닐라 콜드브루"),
            Map.entry("MENU_STRAWBERRY_LATTE", "딸기 라떼"),
            Map.entry("MENU_MATCHA_CREAM_LATTE", "말차 크림 라떼"),
            Map.entry("MENU_DECAF_AMERICANO", "디카페인 아메리카노"),
            Map.entry("MENU_DECAF_LATTE", "디카페인 카페라떼"),
            Map.entry("MENU_DECAF_COLD_BREW", "디카페인 콜드브루"),
            Map.entry("MENU_DECAF_MOCHA", "디카페인 카페모카"),
            Map.entry("MENU_LEMONADE", "레몬에이드"),
            Map.entry("MENU_GREEN_TEA_LATTE", "녹차 라떼"),
            Map.entry("MENU_CHOCO_LATTE", "초코 라떼"),
            Map.entry("MENU_YUJA_TEA", "유자차"),
            Map.entry("NEW", "신메뉴"),
            Map.entry("COFFEE", "커피"),
            Map.entry("DECAF", "디카페인"),
            Map.entry("DRINK", "음료"),
            Map.entry("SHOT_ADD", "샷 추가"),
            Map.entry("SHOT_DECAF_ADD", "디카페인 샷 추가"),
            Map.entry("SYRUP_VANILLA", "바닐라 시럽"),
            Map.entry("SYRUP_HAZELNUT", "헤이즐넛 시럽"),
            Map.entry("WHIPPED_CREAM", "휘핑크림"),
            Map.entry("TOPPING_BLACK_SESAME", "흑임자 토핑"),
            Map.entry("LEMON_SLICE_ADD", "레몬 슬라이스"),
            Map.entry("HONEY_ADD", "꿀 추가"),
            Map.entry("SPARKLING_STRONG", "탄산 강하게"),
            Map.entry("ICE_LESS", "얼음 적게"),
            Map.entry("ICE_NORMAL", "얼음 보통"),
            Map.entry("ICE_MORE", "얼음 많이"),
            Map.entry("STRENGTH_LIGHT", "연하게"),
            Map.entry("STRENGTH_NORMAL", "커피 농도 기본"),
            Map.entry("SWEET_LESS", "덜 달게"),
            Map.entry("SWEET_NORMAL", "단맛 기본"),
            Map.entry("STRAW_NO", "빨대 없음"),
            Map.entry("STRAW_YES", "빨대 받기"),
            Map.entry("TEMP_HOT", "따뜻하게(HOT)"),
            Map.entry("TEMP_ICE", "차갑게(ICE)"),
            Map.entry("SIZE_REGULAR", "Regular"),
            Map.entry("SIZE_LARGE", "Large"),
            Map.entry("SIZE_EXTRA", "Extra"),
            Map.entry("MENU_BULGOGI_BURGER", "불고기버거"),
            Map.entry("MENU_CHICKEN_BURGER", "치킨버거"),
            Map.entry("MENU_CHEESE_BURGER", "치즈버거"),
            Map.entry("MENU_SPICY_BURGER", "매운버거"),
            Map.entry("MENU_SHRIMP_BURGER", "새우버거"),
            Map.entry("MENU_CLASSIC_CHEESE_BURGER", "치즈버거"),
            Map.entry("MENU_WING", "윙"),
            Map.entry("MENU_FILLET", "휠레"),
            Map.entry("MENU_DRUMSTICK", "다리 1조각"),
            Map.entry("MENU_BONELESS", "순살치킨"),
            Map.entry("MENU_FRIES", "감자튀김"),
            Map.entry("MENU_SEASONED_FRIES", "양념감자"),
            Map.entry("MENU_CHEESE_STICK", "치즈스틱"),
            Map.entry("MENU_COLESLAW", "코울슬로"),
            Map.entry("MENU_COLA", "콜라"),
            Map.entry("MENU_ZERO_COLA", "제로콜라"),
            Map.entry("MENU_CIDER", "사이다"),
            Map.entry("MENU_ORANGE_JUICE", "오렌지주스"),
            Map.entry("MENU_SOFT_CONE", "소프트콘"),
            Map.entry("MENU_SUNDAE_PLAIN", "선데이"),
            Map.entry("MENU_TORNADO_CHOCO_COOKIE", "쿠키 선데이"),
            Map.entry("MENU_SUNDAE_HERSHEY_CHOCO", "초코 선데이"),
            Map.entry("PIECE_2", "2조각"),
            Map.entry("PIECE_4", "4조각"),
            Map.entry("SIZE_R", "R 사이즈"),
            Map.entry("SIZE_L", "L 사이즈"),
            Map.entry("SAUCE_SWEET_SOUR", "스위트앤사워"),
            Map.entry("SAUCE_HONEY_MUSTARD", "허니머스타드"),
            Map.entry("SAUCE_CREAMY", "크리미양념"),
            Map.entry("SAUCE_SOY_HONEY", "소이허니"),
            Map.entry("SAUCE_YANGNYEOM", "양념치킨"),
            Map.entry("FLAVOR_ONION", "어니언"),
            Map.entry("FLAVOR_CHEESE", "치즈"),
            Map.entry("FLAVOR_CHILI", "칠리"),
            Map.entry("MENU_FIRE_WING", "윙 2조각"),
            Map.entry("MENU_CHICKEN_FILLET", "휠레 2조각"),
            Map.entry("MENU_CHICKEN_LEG", "다리 1조각"),
            Map.entry("MENU_FRIED_BONELESS_CHICKEN", "순살치킨"),
            Map.entry("MEAL_SINGLE", "단품"),
            Map.entry("MEAL_SET", "세트"),
            Map.entry("MEAL_LARGE_SET", "라지 세트"),
            Map.entry("SIDE_FRIES", "감자튀김"),
            Map.entry("SIDE_CHEESE_STICK", "치즈스틱"),
            Map.entry("SIDE_CHEESE_STICKS", "치즈스틱"),
            Map.entry("SIDE_SEASONED_FRIES", "양념감자"),
            Map.entry("SIDE_COLESLAW", "코울슬로"),
            Map.entry("SIDE_SALAD", "샐러드"),
            Map.entry("SIDE_NUGGETS", "치킨너겟"),
            Map.entry("DRINK_COLA", "콜라"),
            Map.entry("DRINK_ZERO_COLA", "제로콜라"),
            Map.entry("DRINK_CIDER", "사이다"),
            Map.entry("DRINK_ORANGE", "오렌지"),
            Map.entry("DRINK_ORANGE_JUICE", "오렌지주스"),
            Map.entry("DESSERT_SOFT_CONE", "소프트콘"),
            Map.entry("DESSERT_SUNDAE_PLAIN", "선데이"),
            Map.entry("DESSERT_TORNADO_CHOCO_COOKIE", "쿠키 선데이"),
            Map.entry("DESSERT_SUNDAE_HERSHEY_CHOCO", "초코 선데이"),
            Map.entry("PAY_CARD", "신용·체크카드"),
            Map.entry("PAY_MOBILE", "모바일페이"),
            Map.entry("PAY_GIFT_CARD", "기프트카드")
    );

    private KioskCodeLabels() {
    }

    static String label(String code) {
        return code == null ? null : LABELS.getOrDefault(code, code);
    }

    /** 앞 단어의 받침에 맞춰 '을' 또는 '를'을 붙인다. 한글이 아니면 '를'을 붙인다. */
    static String withObjectParticle(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        char last = word.charAt(word.length() - 1);
        if (last >= 0xAC00 && last <= 0xD7A3) {
            return word + (((last - 0xAC00) % 28) == 0 ? "를" : "을");
        }
        return word + "를";
    }
}
