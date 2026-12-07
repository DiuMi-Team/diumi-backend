# 패스트푸드 프론트엔드-백엔드 연동 코드표

카페를 제외한 패스트푸드 화면의 연동 규칙이다. 모든 코드는 대문자 `SNAKE_CASE`로 전송한다.

## 1. 공통 원칙

- 카테고리 탭 전환은 화면 탐색이므로 행동 기록 API를 호출하지 않는다.
  - 현재 미션의 `SELECT_MENU` 단계에서 카테고리 코드를 `SELECT` 행동으로 보내면 오답으로 채점될 수 있다.
- 실제 메뉴를 누른 시점부터 행동 기록 API를 호출한다.
- `step_id`는 프론트에서 임의로 만들지 않고 세션/시나리오 API가 반환한 실제 ID를 사용한다.
- `screen_code`는 AI 연결 요청에만 사용한다. 행동 기록의 `target_code`와 혼용하지 않는다.
- 장바구니의 최종 상태는 `ORDER_REVIEW` 단계에서 `action_data.items`로 전송한다.
- 기존 미션 201·202에서 사용 중인 코드는 변경하지 않는다.

## 2. 카테고리 코드

카테고리 코드는 프론트의 선택 상태 및 분석용 코드다. 현재는 행동 기록 API로 전송하지 않는다.

| 화면 표시 | category_code |
|---|---|
| 추천 | `CATEGORY_RECOMMENDED` |
| 버거 | `CATEGORY_BURGER` |
| 치킨 | `CATEGORY_CHICKEN` |
| 사이드 | `CATEGORY_SIDE` |
| 음료 | `CATEGORY_DRINK` |
| 디저트 | `CATEGORY_DESSERT` |

## 3. 메뉴 target_code

### 3.1 추천

추천 탭은 기존 화면의 메뉴와 코드를 그대로 사용한다.

| 화면 표시 | target_code |
|---|---|
| 불고기버거 | `MENU_BULGOGI_BURGER` |
| 치즈버거 | `MENU_CHEESE_BURGER` |
| 치킨버거 | `MENU_CHICKEN_BURGER` |
| 매운버거 | `MENU_SPICY_BURGER` |

### 3.2 버거

| 화면 표시 | target_code | 비고 |
|---|---|---|
| 불고기버거 | `MENU_BULGOGI_BURGER` | 기존 미션 201 코드 유지 |
| 새우버거 | `MENU_SHRIMP_BURGER` | 신규 |
| 핫크리스피치킨버거 | `MENU_CHICKEN_BURGER` | 기존 미션 202의 치킨버거 코드에 연결 |
| 클래식치즈버거 | `MENU_CLASSIC_CHEESE_BURGER` | 신규 |

> 미션 202가 현재 `MENU_CHICKEN_BURGER`를 정답으로 사용하므로 핫크리스피치킨버거에 이 코드를 우선 연결한다. 제품명을 엄밀하게 분리하려면 미션 202의 문구와 `target_data`를 함께 변경하는 새 마이그레이션이 필요하다.

### 3.3 치킨

| 화면 표시 | target_code |
|---|---|
| 화이어윙 | `MENU_FIRE_WING` |
| 치킨휠레 | `MENU_CHICKEN_FILLET` |
| 치킨다리 | `MENU_CHICKEN_LEG` |
| 후라이드 순살치킨 | `MENU_FRIED_BONELESS_CHICKEN` |

### 3.4 사이드

| 화면 표시 | target_code | 비고 |
|---|---|---|
| 포테이토 | `SIDE_FRIES` | 기존 미션 코드 유지 |
| 양념감자 | `SIDE_SEASONED_FRIES` | 신규 |
| 치즈스틱 | `SIDE_CHEESE_STICKS` | 신규 |
| 코울슬로 | `SIDE_COLESLAW` | 신규 |

### 3.5 음료

| 화면 표시 | target_code | 비고 |
|---|---|---|
| 콜라 | `DRINK_COLA` | 기존 미션 코드 유지 |
| 제로슈거콜라 | `DRINK_ZERO_COLA` | 기존 미션 코드 유지 |
| 사이다 | `DRINK_CIDER` | 신규 |
| 오렌지주스(PET) | `DRINK_ORANGE_JUICE` | 신규 |

### 3.6 디저트

| 화면 표시 | target_code |
|---|---|
| 소프트콘 | `DESSERT_SOFT_CONE` |
| 선데아이스크림 플레인 | `DESSERT_SUNDAE_PLAIN` |
| 토네이도 초코쿠키 | `DESSERT_TORNADO_CHOCO_COOKIE` |
| 선데 허쉬초코 | `DESSERT_SUNDAE_HERSHEY_CHOCO` |

## 4. 옵션 target_code

### 4.1 공통 구성·크기·수량

| 선택 항목 | target_code |
|---|---|
| 단품/버거만 | `MEAL_SINGLE` |
| 세트 | `MEAL_SET` |
| 라지 세트 | `MEAL_LARGE_SET` |
| R/기본 크기 | `SIZE_REGULAR` |
| L/큰 크기 | `SIZE_LARGE` |
| 수량 증가 | `QUANTITY_PLUS` |
| 수량 감소 | `QUANTITY_MINUS` |

### 4.2 버거

| 선택 항목 | target_code |
|---|---|
| 빵 변경 안 함 | `BUN_DEFAULT` |
| 버터번 | `BUN_BUTTER` |
| 모짜번 | `BUN_MOZZA` |
| 치즈 추가 | `TOPPING_CHEESE` |
| 베이컨 추가 | `TOPPING_BACON` |
| 토마토 추가 | `TOPPING_TOMATO` |
| 비프패티 추가 | `TOPPING_BEEF_PATTY` |

세트 사이드와 음료는 메뉴 코드인 `SIDE_*`, `DRINK_*`를 그대로 옵션 `target_code`로 사용한다.

### 4.3 치킨

| 선택 항목 | target_code |
|---|---|
| 2조각 | `PIECES_2` |
| 4조각 | `PIECES_4` |
| 스위트앤사워 소스 | `SAUCE_SWEET_AND_SOUR` |
| 허니머스타드 소스 | `SAUCE_HONEY_MUSTARD` |
| 크리미양념 소스 | `SAUCE_CREAMY_SEASONED` |
| 소이허니 소스 | `SAUCE_SOY_HONEY` |
| 양념치킨 소스 | `SAUCE_SEASONED_CHICKEN` |

### 4.4 양념감자

| 선택 항목 | target_code |
|---|---|
| 오니언 | `FLAVOR_ONION` |
| 치즈 | `FLAVOR_CHEESE` |
| 칠리 | `FLAVOR_CHILI` |

### 4.5 버튼

| 버튼 | target_code |
|---|---|
| 다음 | `BUTTON_NEXT` |
| 주문담기 | `BUTTON_ADD_TO_CART` |
| 선택한 메뉴 보기/장바구니 이동 | `BUTTON_GO_CART` |
| 결제하기/주문 진행 | `BUTTON_ORDER` |
| 주문 완료 | `BUTTON_DONE` |

## 5. AI screen_code

아래 코드는 새 디자인의 화면별 버튼 정보를 AI에게 전달하기 위한 값이다. 백엔드의 AI 화면 정보 시드에도 동일하게 등록해야 한다.

### 5.1 메뉴 목록 화면

| 현재 화면 | screen_code |
|---|---|
| 추천 메뉴 | `FASTFOOD_MENU_RECOMMENDED` |
| 버거 메뉴 | `FASTFOOD_MENU_BURGER` |
| 치킨 메뉴 | `FASTFOOD_MENU_CHICKEN` |
| 사이드 메뉴 | `FASTFOOD_MENU_SIDE` |
| 음료 메뉴 | `FASTFOOD_MENU_DRINK` |
| 디저트 메뉴 | `FASTFOOD_MENU_DESSERT` |

### 5.2 옵션 팝업

| 현재 화면 | screen_code |
|---|---|
| 버거 옵션 | `FASTFOOD_OPTION_BURGER` |
| 화이어윙 옵션 | `FASTFOOD_OPTION_FIRE_WING` |
| 치킨휠레 옵션 | `FASTFOOD_OPTION_CHICKEN_FILLET` |
| 치킨다리 옵션 | `FASTFOOD_OPTION_CHICKEN_LEG` |
| 순살치킨 옵션 | `FASTFOOD_OPTION_BONELESS_CHICKEN` |
| 포테이토 옵션 | `FASTFOOD_OPTION_FRIES` |
| 양념감자 옵션 | `FASTFOOD_OPTION_SEASONED_FRIES` |
| 치즈스틱 옵션 | `FASTFOOD_OPTION_CHEESE_STICKS` |
| 코울슬로 옵션 | `FASTFOOD_OPTION_COLESLAW` |
| 음료 옵션 | `FASTFOOD_OPTION_DRINK` |
| 디저트 옵션 | `FASTFOOD_OPTION_DESSERT` |

결제 등 기존 화면은 기존 코드를 유지한다.

| 화면 | 기존 screen_code |
|---|---|
| 매장/포장 | `SELECT_ORDER_TYPE` |
| 추가 메뉴 | `SELECT_EXTRA_MENU` |
| 주문 확인 | `ORDER_REVIEW` |
| 결제 방법 | `SELECT_PAYMENT` |
| 카드 결제 | `PAY_CARD` |
| 모바일 결제 | `PAY_MOBILE` |
| 바코드/QR 결제 | `PAY_BARCODE` |
| 주문 완료 | `ORDER_COMPLETE` |

## 6. 단계별 API 전송 규칙

현재 패스트푸드 시나리오의 실제 단계 ID는 21~29이며 메뉴 선택은 22부터 시작한다.

| 상황 | step_code | action_type | target_code | action_data |
|---|---|---|---|---|
| 카테고리 탭 전환 | `SELECT_MENU` | 전송하지 않음 | 전송하지 않음 | 프론트 상태만 변경 |
| 메뉴 선택 | `SELECT_MENU` | `SELECT` | 선택한 메뉴 코드 | `null` |
| 단품/세트, 크기, 맛, 소스 등 | `SELECT_MEAL_TYPE` | `OPTION` | 선택한 옵션 코드 | 선택 결과 일부 또는 `null` |
| 수량 변경 | `SELECT_MEAL_TYPE` | `QUANTITY` | `QUANTITY_PLUS` 또는 `QUANTITY_MINUS` | `{"quantity": 변경된 수량}` |
| 옵션 확정/담기 | `ADD_TO_CART` | `NEXT` | `BUTTON_ADD_TO_CART` | 완성된 `item` 권장 |
| 장바구니 이동 | `SELECT_EXTRA_MENU` | `NEXT` | `BUTTON_GO_CART` | `null` |
| 주문 진행 | `ORDER_REVIEW` | `NEXT` | `BUTTON_ORDER` | `{"items": [...]}` 필수 |

> 현재 `SELECT_MEAL_TYPE`이라는 단계 이름은 버거에는 맞지만 치킨·사이드·음료 옵션까지 포괄하지 못한다. 모든 카테고리를 정식 미션 대상으로 사용할 때는 단계 코드를 `SELECT_OPTION`처럼 일반화하는 별도 마이그레이션을 검토한다. 기존 미션 201·202만 유지하는 동안은 step ID와 단계 순서를 바꾸지 않는다.

## 7. action_data 표준 형식

메뉴 종류마다 존재하는 필드만 포함한다. 없는 값을 `null`로 채울 필요는 없다.

```json
{
  "menu": "MENU_BULGOGI_BURGER",
  "category": "CATEGORY_BURGER",
  "quantity": 1,
  "meal_type": "MEAL_SET",
  "bun": "BUN_DEFAULT",
  "size": "SIZE_REGULAR",
  "pieces": 2,
  "sauce": "SAUCE_HONEY_MUSTARD",
  "flavor": "FLAVOR_CHEESE",
  "side": "SIDE_FRIES",
  "side_size": "SIZE_REGULAR",
  "drink": "DRINK_COLA",
  "drink_size": "SIZE_REGULAR",
  "toppings": ["TOPPING_CHEESE"]
}
```

### 버거 세트 예시

```json
{
  "menu": "MENU_BULGOGI_BURGER",
  "category": "CATEGORY_BURGER",
  "quantity": 1,
  "meal_type": "MEAL_SET",
  "bun": "BUN_DEFAULT",
  "side": "SIDE_FRIES",
  "side_size": "SIZE_REGULAR",
  "drink": "DRINK_COLA",
  "drink_size": "SIZE_REGULAR",
  "toppings": []
}
```

### 양념감자 예시

```json
{
  "menu": "SIDE_SEASONED_FRIES",
  "category": "CATEGORY_SIDE",
  "quantity": 1,
  "size": "SIZE_REGULAR",
  "flavor": "FLAVOR_CHEESE"
}
```

### 치킨휠레 예시

```json
{
  "menu": "MENU_CHICKEN_FILLET",
  "category": "CATEGORY_CHICKEN",
  "quantity": 1,
  "pieces": 2,
  "sauce": "SAUCE_SWEET_AND_SOUR"
}
```

### 주문 진행 예시

```json
{
  "step_id": 27,
  "action_type": "NEXT",
  "target_code": "BUTTON_ORDER",
  "action_data": {
    "items": [
      {
        "menu": "MENU_BULGOGI_BURGER",
        "category": "CATEGORY_BURGER",
        "quantity": 1,
        "meal_type": "MEAL_SET",
        "bun": "BUN_DEFAULT",
        "side": "SIDE_FRIES",
        "side_size": "SIZE_REGULAR",
        "drink": "DRINK_COLA",
        "drink_size": "SIZE_REGULAR",
        "toppings": []
      }
    ]
  },
  "occurred_at": "2026-12-05T15:00:00+09:00"
}
```

## 8. 백엔드 구현 체크리스트

- [ ] 위 신규 `screen_code`를 AI 화면 정보/버튼 시드에 등록
- [ ] `KioskCodeLabels`에 신규 메뉴·옵션 한글 이름 등록
- [ ] 신규 메뉴를 사용하는 미션을 만들 경우 `mission.target_data`와 `conditions` 추가
- [ ] 메뉴 종류별 `action_data.items` 결과 판정 테스트 추가
- [ ] 신규 화면별 AI 연결 테스트 추가
- [ ] 자유 체험에서 모든 메뉴·옵션 행동이 `is_valid = null`로 저장되는지 확인
- [ ] 실전 미션에서 카테고리 탭 클릭을 행동 API로 보내지 않는지 프론트와 확인
- [ ] Swagger 행동 기록 예시에 버거·치킨·사이드 항목 추가

