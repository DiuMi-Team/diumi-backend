-- 팀 공용 '디우미 메뉴 코드표.xlsx'의 패스트푸드 추가 탭을 기준으로
-- V15/V16에서 사용한 추가 메뉴·옵션 버튼 코드를 정정한다.
-- 기존 미션과 버거 세트 옵션에서 쓰는 SIDE_*, DRINK_*, SIZE_REGULAR/LARGE 코드는 유지한다.

-- 버거 탭
UPDATE ai_screen_button SET button_code = 'MENU_CHEESE_BURGER'
WHERE screen_id = 1216 AND button_code = 'MENU_CLASSIC_CHEESE_BURGER';

-- 치킨 탭
UPDATE ai_screen_button SET button_code = 'MENU_WING' WHERE screen_id = 1217 AND button_code = 'MENU_FIRE_WING';
UPDATE ai_screen_button SET button_code = 'MENU_FILLET' WHERE screen_id = 1217 AND button_code = 'MENU_CHICKEN_FILLET';
UPDATE ai_screen_button SET button_code = 'MENU_DRUMSTICK' WHERE screen_id = 1217 AND button_code = 'MENU_CHICKEN_LEG';
UPDATE ai_screen_button SET button_code = 'MENU_BONELESS' WHERE screen_id = 1217 AND button_code = 'MENU_FRIED_BONELESS_CHICKEN';

-- 사이드 탭
UPDATE ai_screen_button SET button_code = 'MENU_FRIES' WHERE screen_id = 1218 AND button_code = 'SIDE_FRIES';
UPDATE ai_screen_button SET button_code = 'MENU_SEASONED_FRIES' WHERE screen_id = 1218 AND button_code = 'SIDE_SEASONED_FRIES';
UPDATE ai_screen_button SET button_code = 'MENU_CHEESE_STICK' WHERE screen_id = 1218 AND button_code = 'SIDE_CHEESE_STICKS';
UPDATE ai_screen_button SET button_code = 'MENU_COLESLAW' WHERE screen_id = 1218 AND button_code = 'SIDE_COLESLAW';

-- 음료 탭
UPDATE ai_screen_button SET button_code = 'MENU_COLA' WHERE screen_id = 1219 AND button_code = 'DRINK_COLA';
UPDATE ai_screen_button SET button_code = 'MENU_ZERO_COLA' WHERE screen_id = 1219 AND button_code = 'DRINK_ZERO_COLA';
UPDATE ai_screen_button SET button_code = 'MENU_CIDER' WHERE screen_id = 1219 AND button_code = 'DRINK_CIDER';
UPDATE ai_screen_button SET button_code = 'MENU_ORANGE_JUICE' WHERE screen_id = 1219 AND button_code = 'DRINK_ORANGE_JUICE';

-- 디저트 탭
UPDATE ai_screen_button SET button_code = 'MENU_SOFT_CONE' WHERE screen_id = 1220 AND button_code = 'DESSERT_SOFT_CONE';
UPDATE ai_screen_button SET button_code = 'MENU_SUNDAE_PLAIN' WHERE screen_id = 1220 AND button_code = 'DESSERT_SUNDAE_PLAIN';
UPDATE ai_screen_button SET button_code = 'MENU_TORNADO_CHOCO_COOKIE' WHERE screen_id = 1220 AND button_code = 'DESSERT_TORNADO_CHOCO_COOKIE';
UPDATE ai_screen_button SET button_code = 'MENU_SUNDAE_HERSHEY_CHOCO' WHERE screen_id = 1220 AND button_code = 'DESSERT_SUNDAE_HERSHEY_CHOCO';

-- 윙·휠레 옵션
UPDATE ai_screen_button SET button_code = 'PIECE_2' WHERE screen_id IN (1222, 1223) AND button_code = 'PIECES_2';
UPDATE ai_screen_button SET button_code = 'PIECE_4' WHERE screen_id IN (1222, 1223) AND button_code = 'PIECES_4';
UPDATE ai_screen_button SET button_code = 'SAUCE_SWEET_SOUR' WHERE screen_id = 1223 AND button_code = 'SAUCE_SWEET_AND_SOUR';

-- 순살치킨 옵션
UPDATE ai_screen_button SET button_code = 'SIZE_R' WHERE screen_id = 1225 AND button_code = 'SIZE_REGULAR';
UPDATE ai_screen_button SET button_code = 'SIZE_L' WHERE screen_id = 1225 AND button_code = 'SIZE_LARGE';
UPDATE ai_screen_button SET button_code = 'SAUCE_CREAMY' WHERE screen_id = 1225 AND button_code = 'SAUCE_CREAMY_SEASONED';
UPDATE ai_screen_button SET button_code = 'SAUCE_YANGNYEOM' WHERE screen_id = 1225 AND button_code = 'SAUCE_SEASONED_CHICKEN';

-- 감자튀김·음료 옵션
UPDATE ai_screen_button SET button_code = 'SIZE_R' WHERE screen_id IN (1226, 1230) AND button_code = 'SIZE_REGULAR';
UPDATE ai_screen_button SET button_code = 'SIZE_L' WHERE screen_id IN (1226, 1230) AND button_code = 'SIZE_LARGE';

-- 최종 디자인 표시 이름은 유지하고, 옵션의 가격과 기본값은 코드표를 반영한다.
UPDATE ai_screen_context SET description = '진행바 2/9 메뉴 선택 화면입니다. 버거 탭이 선택되어 있고 불고기버거, 새우버거, 치킨버거, 치즈버거가 보입니다. 버거를 고르면 세트·단품 선택 화면으로 이동합니다.' WHERE screen_id = 1216;
UPDATE ai_screen_context SET description = '진행바 2/9 메뉴 선택 화면입니다. 음료 탭이 선택되어 있고 콜라, 제로콜라, 사이다, 오렌지주스가 보입니다. 탄산음료는 R 또는 L 크기와 수량을 고르고 오렌지주스는 수량만 고릅니다.' WHERE screen_id = 1219;
UPDATE ai_screen_button SET label = '제로콜라', description = '크기와 수량을 고를 수 있는 무설탕 탄산음료' WHERE screen_id = 1219 AND button_code = 'MENU_ZERO_COLA';
UPDATE ai_screen_button SET label = '오렌지주스', description = '수량을 고르는 병 음료' WHERE screen_id = 1219 AND button_code = 'MENU_ORANGE_JUICE';

UPDATE ai_screen_button
SET description = CASE screen_id
    WHEN 1222 THEN '윙 2조각을 선택합니다. 기본 가격은 3,400원입니다.'
    WHEN 1223 THEN '휠레 2조각을 선택합니다. 기본 가격은 3,300원입니다.'
END
WHERE screen_id IN (1222, 1223) AND button_code = 'PIECE_2';

UPDATE ai_screen_button
SET description = CASE screen_id
    WHEN 1222 THEN '윙 4조각을 선택합니다. 메뉴 가격은 5,700원입니다.'
    WHEN 1223 THEN '휠레 4조각을 선택합니다. 메뉴 가격은 5,500원입니다.'
END
WHERE screen_id IN (1222, 1223) AND button_code = 'PIECE_4';

UPDATE ai_screen_button SET description = '기본 크기입니다. 메뉴 가격은 11,300원입니다.' WHERE screen_id = 1225 AND button_code = 'SIZE_R';
UPDATE ai_screen_button SET description = '큰 크기입니다. 메뉴 가격은 18,600원입니다.' WHERE screen_id = 1225 AND button_code = 'SIZE_L';
UPDATE ai_screen_button SET description = '기본 소스입니다. 추가 요금은 없습니다.' WHERE screen_id = 1225 AND button_code = 'SAUCE_CREAMY';
UPDATE ai_screen_button SET description = '기본 크기입니다. 메뉴 가격은 2,100원입니다.' WHERE screen_id = 1226 AND button_code = 'SIZE_R';
UPDATE ai_screen_button SET description = '큰 크기입니다. 메뉴 가격은 2,600원입니다.' WHERE screen_id = 1226 AND button_code = 'SIZE_L';
UPDATE ai_screen_button SET description = '기본 맛인 어니언을 선택합니다.' WHERE screen_id = 1227 AND button_code = 'FLAVOR_ONION';
UPDATE ai_screen_button SET description = '기본 크기입니다. 추가 요금은 없습니다.' WHERE screen_id = 1230 AND button_code = 'SIZE_R';
UPDATE ai_screen_button SET description = '큰 크기입니다. 200원이 추가됩니다.' WHERE screen_id = 1230 AND button_code = 'SIZE_L';

-- FO12에서 크기 선택이 없는 오렌지주스는 별도 화면 정보로 제공한다.
INSERT INTO ai_screen_context
    (screen_id, scenario_type, screen_code, screen_name, description, is_active)
VALUES
    (1232, 'FAST_FOOD', 'FASTFOOD_OPTION_ORANGE_JUICE', '오렌지주스 옵션',
     '오렌지주스(2,600원)는 크기가 하나뿐입니다. 수량과 금액을 확인한 뒤 주문담기를 눌러 주세요.', TRUE);

INSERT INTO ai_screen_button
    (screen_id, button_code, label, description, display_order)
VALUES
    (1232, 'QUANTITY_MINUS', '−', '수량을 하나 줄입니다', 1),
    (1232, 'QUANTITY_PLUS', '＋', '수량을 하나 늘립니다', 2),
    (1232, 'BUTTON_ADD_TO_CART', '주문담기', '선택한 수량을 장바구니에 담습니다', 3);
