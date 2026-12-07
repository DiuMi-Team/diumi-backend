-- 프론트 최종 디자인에 맞춰 추천 탭 구성과 버거 이름을 정정한다.
-- V15는 이미 배포될 수 있으므로 수정하지 않고 후속 마이그레이션으로 반영한다.

UPDATE ai_screen_context
SET description = '진행바 2/9 메뉴 선택 화면입니다. 왼쪽에 추천·버거·치킨·사이드·음료·디저트 탭이 있고 추천 탭이 선택되어 있습니다. 오른쪽에는 불고기버거, 치즈버거, 치킨버거, 매운버거가 보입니다.'
WHERE screen_id = 1215;

UPDATE ai_screen_context
SET description = '진행바 2/9 메뉴 선택 화면입니다. 버거 탭이 선택되어 있고 불고기버거, 새우버거, 치킨버거, 치즈버거가 보입니다. 메뉴를 누르면 같은 화면 위에 버거 옵션 팝업이 열립니다.'
WHERE screen_id = 1216;

UPDATE ai_screen_context SET description = '진행바 2/9 메뉴 선택 화면입니다. 치킨 탭이 선택되어 있고 윙 2조각, 휠레 2조각, 다리 1조각, 순살치킨이 보입니다. 메뉴에 따라 조각 수, 크기, 소스와 수량을 고릅니다.' WHERE screen_id = 1217;
UPDATE ai_screen_context SET description = '진행바 2/9 메뉴 선택 화면입니다. 사이드 탭이 선택되어 있고 감자튀김, 양념감자, 치즈스틱, 코울슬로가 보입니다. 감자튀김은 크기, 양념감자는 맛을 추가로 고릅니다.' WHERE screen_id = 1218;
UPDATE ai_screen_context SET description = '진행바 2/9 메뉴 선택 화면입니다. 디저트 탭이 선택되어 있고 소프트콘, 선데이, 쿠키 선데이, 초코 선데이가 보입니다. 별도 맛 선택 없이 수량을 확인합니다.' WHERE screen_id = 1220;
UPDATE ai_screen_context SET screen_name = '윙 옵션', description = '윙의 조각 수와 주문 수량을 고르는 팝업입니다. 2조각 또는 4조각을 고르고 주문담기를 누릅니다.' WHERE screen_id = 1222;
UPDATE ai_screen_context SET screen_name = '휠레 옵션', description = '휠레의 조각 수, 소스와 주문 수량을 고르는 팝업입니다. 2조각 또는 4조각과 소스를 고른 뒤 주문담기를 누릅니다.' WHERE screen_id = 1223;
UPDATE ai_screen_context SET screen_name = '다리 옵션', description = '다리는 별도 크기나 소스 선택 없이 수량을 확인하고 주문담기를 누릅니다.' WHERE screen_id = 1224;
UPDATE ai_screen_context SET screen_name = '순살치킨 옵션', description = '순살치킨의 R 또는 L 크기, 포함 소스와 팩 수량을 고르는 팝업입니다. 소스 한 가지를 고른 뒤 주문담기를 누릅니다.' WHERE screen_id = 1225;
UPDATE ai_screen_context SET screen_name = '감자튀김 옵션', description = '감자튀김의 R 또는 L 크기와 수량을 고른 뒤 주문담기를 누르는 팝업입니다.' WHERE screen_id = 1226;

UPDATE ai_screen_button
SET button_code = 'MENU_BULGOGI_BURGER', label = '불고기버거', description = '추천 목록의 불고기버거'
WHERE screen_id = 1215 AND display_order = 1;

UPDATE ai_screen_button
SET button_code = 'MENU_CHEESE_BURGER', label = '치즈버거', description = '추천 목록의 치즈버거'
WHERE screen_id = 1215 AND display_order = 2;

UPDATE ai_screen_button
SET button_code = 'MENU_CHICKEN_BURGER', label = '치킨버거', description = '추천 목록의 치킨버거'
WHERE screen_id = 1215 AND display_order = 3;

UPDATE ai_screen_button
SET button_code = 'MENU_SPICY_BURGER', label = '매운버거', description = '추천 목록의 매운버거'
WHERE screen_id = 1215 AND display_order = 4;

UPDATE ai_screen_button
SET label = '불고기버거', description = '불고기버거 메뉴'
WHERE screen_id = 1216 AND button_code = 'MENU_BULGOGI_BURGER';

UPDATE ai_screen_button
SET label = '새우버거', description = '새우버거 메뉴'
WHERE screen_id = 1216 AND button_code = 'MENU_SHRIMP_BURGER';

UPDATE ai_screen_button SET label = '치킨버거', description = '치킨버거 메뉴' WHERE screen_id = 1216 AND button_code = 'MENU_CHICKEN_BURGER';
UPDATE ai_screen_button SET label = '치즈버거', description = '치즈버거 메뉴' WHERE screen_id = 1216 AND button_code = 'MENU_CLASSIC_CHEESE_BURGER';
UPDATE ai_screen_button SET label = '윙 2조각', description = '조각 수를 고를 수 있는 치킨 메뉴' WHERE screen_id = 1217 AND button_code = 'MENU_FIRE_WING';
UPDATE ai_screen_button SET label = '휠레 2조각', description = '조각 수와 소스를 고를 수 있는 치킨 메뉴' WHERE screen_id = 1217 AND button_code = 'MENU_CHICKEN_FILLET';
UPDATE ai_screen_button SET label = '다리 1조각', description = '수량을 고르는 치킨 메뉴' WHERE screen_id = 1217 AND button_code = 'MENU_CHICKEN_LEG';
UPDATE ai_screen_button SET label = '순살치킨', description = '크기와 소스를 고를 수 있는 순살치킨 메뉴' WHERE screen_id = 1217 AND button_code = 'MENU_FRIED_BONELESS_CHICKEN';
UPDATE ai_screen_button SET label = '감자튀김', description = 'R 또는 L 크기를 고를 수 있는 감자튀김' WHERE screen_id = 1218 AND button_code = 'SIDE_FRIES';
UPDATE ai_screen_button SET label = '선데이', description = '수량을 고르는 선데이' WHERE screen_id = 1220 AND button_code = 'DESSERT_SUNDAE_PLAIN';
UPDATE ai_screen_button SET label = '쿠키 선데이', description = '수량을 고르는 쿠키 선데이' WHERE screen_id = 1220 AND button_code = 'DESSERT_TORNADO_CHOCO_COOKIE';
UPDATE ai_screen_button SET label = '초코 선데이', description = '수량을 고르는 초코 선데이' WHERE screen_id = 1220 AND button_code = 'DESSERT_SUNDAE_HERSHEY_CHOCO';
UPDATE ai_screen_button SET label = '감자튀김(R)', description = '기본 세트 사이드' WHERE screen_id = 1221 AND button_code = 'SIDE_FRIES' AND display_order = 6;
UPDATE ai_screen_button SET label = '감자튀김(L)', description = '큰 크기 감자튀김' WHERE screen_id = 1221 AND button_code = 'SIDE_FRIES' AND display_order = 7;
