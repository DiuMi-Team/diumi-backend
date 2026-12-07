-- 프론트 최종 디자인에 맞춰 추천 탭 구성과 버거 이름을 정정한다.
-- V15는 이미 배포될 수 있으므로 수정하지 않고 후속 마이그레이션으로 반영한다.

UPDATE ai_screen_context
SET description = '진행바 2/9 메뉴 선택 화면입니다. 왼쪽에 추천·버거·치킨·사이드·음료·디저트 탭이 있고 추천 탭이 선택되어 있습니다. 오른쪽에는 불고기버거, 치즈버거, 치킨버거, 매운버거가 보입니다.'
WHERE screen_id = 1215;

UPDATE ai_screen_context
SET description = '진행바 2/9 메뉴 선택 화면입니다. 버거 탭이 선택되어 있고 불고기버거, 새우버거, 핫크리스피치킨버거, 클래식치즈버거가 보입니다. 메뉴를 누르면 같은 화면 위에 버거 옵션 팝업이 열립니다.'
WHERE screen_id = 1216;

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
