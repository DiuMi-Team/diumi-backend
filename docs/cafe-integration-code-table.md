# 카페 프론트엔드-백엔드 연동 코드표

카페 실전 화면(Figma `추가 탭`의 CB 음료, CD 디카페인, CN 신메뉴 화면과 기존 커피 화면)의 연동 규칙이다. 메뉴·카테고리·옵션 코드는 팀 공용 `디우미 메뉴 코드표.xlsx`(카페 추가 탭 시트)를 따른다. 모든 코드는 대문자 `SNAKE_CASE`로 전송한다. 패스트푸드 규칙은 `fast-food-integration-code-table.md`를 따른다.

## 1. 공통 원칙

- 카테고리 탭 전환은 화면 탐색이므로 행동 기록 API를 호출하지 않는다.
  - `SELECT_MENU` 단계에서 카테고리 코드를 `SELECT` 행동으로 보내면 오답으로 채점될 수 있다.
- 실제 메뉴를 누른 시점부터 행동 기록 API를 호출한다.
- 유료·무료 옵션 버튼(샷, 시럽, 얼음 양, 단맛, 빨대 등)은 지금처럼 행동 기록 API로 보내지 않는다. 고른 결과는 장바구니 `action_data.items`에 담아 보낸다.
  - 현재 미션의 `SELECT_OPTION` 정답 목록에 이 코드들이 없어서, 행동으로 보내면 틀린 횟수로 세진다.
- `step_id`는 프론트에서 임의로 만들지 않고 세션/시나리오 API가 반환한 실제 ID를 사용한다.
- `screen_code`는 AI 연결 요청에만 사용한다. 행동 기록의 `target_code`와 혼용하지 않는다.
- 장바구니의 최종 상태는 `CART` 단계에서 `BUTTON_ORDER`를 누를 때 `action_data.items`로 전송한다.
- 기존 미션 101·102에서 사용 중인 코드(`MENU_AMERICANO`, `MENU_CAFE_LATTE`, `TEMP_*`, `SIZE_*` 등)는 변경하지 않는다.

## 2. 카테고리 코드

카테고리 코드는 프론트의 선택 상태 및 분석용 코드다. 행동 기록 API로 전송하지 않고, `items`의 `category`에만 넣는다.

| 화면 표시 | category_code |
|---|---|
| 신메뉴 | `NEW` |
| 커피 | `COFFEE` |
| 디카페인 | `DECAF` |
| 음료 | `DRINK` |

## 3. 메뉴 target_code

### 3.1 신메뉴

| 화면 표시 | 가격 | target_code |
|---|---|---|
| 흑임자 라떼 | 5,300원 | `MENU_BLACK_SESAME_LATTE` |
| 바닐라 콜드브루 | 5,500원 | `MENU_VANILLA_COLD_BREW` |
| 딸기 라떼 | 5,200원 | `MENU_STRAWBERRY_LATTE` |
| 말차 크림 라떼 | 5,500원 | `MENU_MATCHA_CREAM_LATTE` |

### 3.2 커피 (기존 코드 유지)

| 화면 표시 | 가격 | target_code |
|---|---|---|
| 아메리카노 | 3,200원 | `MENU_AMERICANO` |
| 카페라떼 | 4,200원 | `MENU_CAFE_LATTE` |
| 콜드브루 | 4,500원 | `MENU_COLD_BREW` |
| 카페모카 | 4,800원 | `MENU_CAFE_MOCHA` |

### 3.3 디카페인

화면에는 커피와 같은 이름에 `디카페인` 표시만 붙지만, 미션 채점에서 일반 커피와 구분해야 하므로 별도 코드를 쓴다.

| 화면 표시 | 가격 | target_code |
|---|---|---|
| (디카페인) 아메리카노 | 3,700원 | `MENU_DECAF_AMERICANO` |
| (디카페인) 카페라떼 | 4,700원 | `MENU_DECAF_LATTE` |
| (디카페인) 콜드브루 | 5,000원 | `MENU_DECAF_COLD_BREW` |
| (디카페인) 카페모카 | 5,300원 | `MENU_DECAF_MOCHA` |

### 3.4 음료

| 화면 표시 | 가격 | target_code | 비고 |
|---|---|---|---|
| 레몬에이드 | 4,800원 | `MENU_LEMONADE` | ICE 전용 |
| 녹차 라떼 | 4,500원 | `MENU_GREEN_TEA_LATTE` | HOT·ICE 모두 가능 |
| 초코 라떼 | 4,500원 | `MENU_CHOCO_LATTE` | HOT·ICE 모두 가능 |
| 유자차 | 4,300원 | `MENU_YUJA_TEA` | HOT·ICE 모두 가능 |

## 4. 옵션 target_code

### 4.1 온도·사이즈·수량 (기존 코드 유지, 행동 기록 API로 전송)

| 선택 항목 | target_code |
|---|---|
| HOT | `TEMP_HOT` |
| ICE | `TEMP_ICE` |
| Regular (연습) | `SIZE_REGULAR` |
| Large | `SIZE_LARGE` |
| Extra (+700원) | `SIZE_EXTRA` |
| 수량 증가 | `QUANTITY_PLUS` |
| 수량 감소 | `QUANTITY_MINUS` |

레몬에이드처럼 ICE 전용 음료는 옵션 화면이 열릴 때 ICE가 미리 선택되어 있다. 프론트가 자동으로 고른 값은 행동으로 보내지 않고, 사용자가 직접 ICE를 다시 누른 경우에만 `TEMP_ICE`를 보낸다.

### 4.2 유료 옵션 (행동 기록 API로 보내지 않음, items의 `paid_options`에만 사용)

| 선택 항목 | 가격 | 나오는 탭 | code |
|---|---|---|---|
| 샷 추가 | 1개당 500원 | 커피, 신메뉴 | `SHOT_ADD` |
| 디카페인 샷 추가 | 1개당 500원 | 디카페인 | `SHOT_DECAF_ADD` |
| 바닐라 시럽 | 1개당 500원 | 커피, 디카페인, 신메뉴 | `SYRUP_VANILLA` |
| 헤이즐넛 시럽 | 1개당 500원 | 커피, 디카페인 | `SYRUP_HAZELNUT` |
| 휘핑크림 | 500원 | 커피, 디카페인, 신메뉴 | `WHIPPED_CREAM` |
| 흑임자 토핑 추가 | 1개당 500원 | 신메뉴 | `TOPPING_BLACK_SESAME` |
| 레몬 슬라이스 추가 | 1개당 500원 | 음료 | `LEMON_SLICE_ADD` |
| 꿀 추가 | 1개당 500원 | 음료 | `HONEY_ADD` |
| 탄산 강하게 | 0원 | 음료 | `SPARKLING_STRONG` |

### 4.3 무료 옵션 (행동 기록 API로 보내지 않음, items에만 사용)

| 항목 | items 키 | 선택지 → code | 기본값 |
|---|---|---|---|
| 얼음 양 | `ice_amount` | 적게 `ICE_LESS` · 보통 `ICE_NORMAL` · 많이 `ICE_MORE` | `ICE_NORMAL` |
| 커피 농도 (커피·디카페인) | `strength` | 연하게 `STRENGTH_LIGHT` · 기본 `STRENGTH_NORMAL` | `STRENGTH_NORMAL` |
| 단맛 (음료·신메뉴) | `sweetness` | 덜 달게 `SWEET_LESS` · 기본 `SWEET_NORMAL` | `SWEET_NORMAL` |
| 빨대 | `straw` | 받지 않기 `STRAW_NO` · 받기 `STRAW_YES` | 커피·디카페인 `STRAW_YES`, 음료·신메뉴 `STRAW_NO` |

### 4.4 버튼 (기존 코드 유지)

| 버튼 | target_code |
|---|---|
| 선택 완료 (옵션 화면) | `BUTTON_ADD_TO_CART` |
| 결제하기 (메뉴 화면, 담은 뒤) | `BUTTON_GO_CART` |
| 다음 (장바구니) | `BUTTON_ORDER` |
| 적립·쿠폰 없이 진행 | `BUTTON_SKIP` |
| 결제 완료 확인 (대기번호) | `BUTTON_DONE` |

`유료 옵션 추가`, `무료 옵션 추가`, `유료 옵션 선택 완료`, `무료 옵션 선택 완료`, `선택한 메뉴 보기`(아무것도 담지 않았을 때)는 화면 이동 버튼이라 행동으로 보내지 않는다.

## 5. AI screen_code

AI 연결 요청(`POST .../ai/connections`)의 `screenCode`에 보낸다. 백엔드 V17 마이그레이션에 화면 설명과 버튼 목록이 들어 있다.

### 5.1 메뉴 화면 (탭별)

| 현재 화면 | screen_code |
|---|---|
| 신메뉴 탭 | `CAFE_MENU_NEW` |
| 커피 탭 | `CAFE_MENU_COFFEE` |
| 디카페인 탭 | `CAFE_MENU_DECAF` |
| 음료 탭 | `CAFE_MENU_DRINK` |

### 5.2 옵션 화면

| 현재 화면 | screen_code |
|---|---|
| 커피 옵션 | `CAFE_OPTION_COFFEE` |
| 디카페인 옵션 (+500원 안내) | `CAFE_OPTION_DECAF` |
| 신메뉴 옵션 (소개 한 줄) | `CAFE_OPTION_NEW` |
| 음료 옵션 (녹차 라떼·초코 라떼·유자차) | `CAFE_OPTION_DRINK` |
| ICE 전용 음료 옵션 (레몬에이드) | `CAFE_OPTION_ICE_ONLY` |

### 5.3 유료·무료 옵션 화면

| 현재 화면 | screen_code |
|---|---|
| 커피 유료 옵션 | `CAFE_PAID_OPTION_COFFEE` |
| 디카페인 유료 옵션 | `CAFE_PAID_OPTION_DECAF` |
| 신메뉴 유료 옵션 | `CAFE_PAID_OPTION_NEW` |
| 음료 유료 옵션 | `CAFE_PAID_OPTION_DRINK` |
| 커피·디카페인 무료 옵션 (얼음 양·커피 농도·빨대) | `CAFE_FREE_OPTION_COFFEE` |
| 음료·신메뉴 무료 옵션 (얼음 양·단맛·빨대) | `CAFE_FREE_OPTION_NONCOFFEE` |

### 5.4 메뉴 코드표(xlsx) 화면 ID·옵션 그룹과의 대응

| 디자인 화면 ID | 코드표 옵션 그룹 | screen_code |
|---|---|---|
| CN01 · CN05 | - | `CAFE_MENU_NEW` |
| (기존 커피 메뉴) | - | `CAFE_MENU_COFFEE` |
| CD01 | - | `CAFE_MENU_DECAF` |
| CB01 · CB05 | - | `CAFE_MENU_DRINK` |
| CN02 | - | `CAFE_OPTION_NEW` |
| CD02 | - | `CAFE_OPTION_DECAF` |
| CB02 (레몬에이드) | - | `CAFE_OPTION_ICE_ONLY` |
| CB02 구조 (녹차 라떼·초코 라떼·유자차, HOT 가능) | - | `CAFE_OPTION_DRINK` |
| (기존 커피 유료 옵션) | - | `CAFE_PAID_OPTION_COFFEE` |
| CN03 | `PAID_NEW` | `CAFE_PAID_OPTION_NEW` |
| CD03 | `PAID_DECAF` | `CAFE_PAID_OPTION_DECAF` |
| CB03 | `PAID_DRINK` | `CAFE_PAID_OPTION_DRINK` |
| RCM05 (기존 화면) | `FREE_COFFEE` | `CAFE_FREE_OPTION_COFFEE` |
| CN04 · CB04 | `FREE_NONCOFFEE` | `CAFE_FREE_OPTION_NONCOFFEE` |

CN05·CB05(메뉴를 더 담아 보세요)는 메뉴를 담은 뒤의 같은 탭 메뉴 화면이라 탭의 `CAFE_MENU_*` 코드를 그대로 보낸다.

### 5.5 기존 화면 (변경 없음)

| 화면 | screen_code |
|---|---|
| 오늘의 미션 | `MISSION_BRIEFING` |
| 매장/포장 | `SELECT_ORDER_TYPE` |
| 장바구니 | `CART` |
| 멤버십·쿠폰 | `MEMBERSHIP` |
| 결제 방식 | `SELECT_PAYMENT` |
| 카드 결제 | `PAY_CARD` |
| 모바일페이 | `PAY_MOBILE` |
| 기프트카드 | `PAY_BARCODE` |
| 결제 완료 | `ORDER_COMPLETE` |

기존 `SELECT_MENU`, `SELECT_OPTION`도 계속 받는다. 새 코드를 아직 보내지 않는 화면은 기존 코드를 보내도 된다.

## 6. 단계별 API 전송 규칙

현재 카페 시나리오의 실제 단계 ID는 11~19다.

| 상황 | step_code (step_id) | action_type | target_code | action_data |
|---|---|---|---|---|
| 카테고리 탭 전환 | `SELECT_MENU` (12) | 전송하지 않음 | 전송하지 않음 | 프론트 상태만 변경 |
| 메뉴 선택 | `SELECT_MENU` (12) | `SELECT` | 선택한 메뉴 코드 | `null` |
| 온도·사이즈 | `SELECT_OPTION` (13) | `OPTION` | `TEMP_*`, `SIZE_*` | `null` |
| 수량 변경 | `SELECT_OPTION` (13) | `QUANTITY` | `QUANTITY_PLUS` 또는 `QUANTITY_MINUS` | `{"quantity": 변경된 수량}` |
| 유료·무료 옵션 | `SELECT_OPTION` (13) | 전송하지 않음 | 전송하지 않음 | items에 반영 |
| 선택 완료 | `SELECT_OPTION` (13) | `NEXT` | `BUTTON_ADD_TO_CART` | 완성된 `item` 권장 |
| 결제하기 | `ADD_MORE_MENU` (14) | `NEXT` | `BUTTON_GO_CART` | `null` |
| 장바구니 다음 | `CART` (15) | `NEXT` | `BUTTON_ORDER` | `{"items": [...]}` 필수 |

## 7. action_data.items 표준 형식

메뉴 종류마다 존재하는 필드만 포함한다. 고르지 않은 무료 옵션은 기본값을 넣거나 키를 빼도 된다. 단, 미션 조건에 들어간 항목은 반드시 보낸다.

```json
{
  "menu": "MENU_DECAF_LATTE",
  "category": "DECAF",
  "quantity": 1,
  "temperature": "TEMP_ICE",
  "size": "SIZE_LARGE",
  "paid_options": { "SHOT_DECAF_ADD": 1, "WHIPPED_CREAM": 1 },
  "ice_amount": "ICE_LESS",
  "strength": "STRENGTH_NORMAL",
  "straw": "STRAW_YES"
}
```

- `paid_options`는 `{코드: 개수}` 객체다. 휘핑크림·탄산 강하게처럼 개수가 없는 옵션은 `1`로 보낸다. 고르지 않았으면 `{}`를 보낸다. 백엔드는 객체를 순서와 관계없이 비교한다.

### 레몬에이드 예시

```json
{
  "menu": "MENU_LEMONADE",
  "category": "DRINK",
  "quantity": 1,
  "temperature": "TEMP_ICE",
  "size": "SIZE_LARGE",
  "paid_options": { "HONEY_ADD": 1 },
  "ice_amount": "ICE_LESS",
  "sweetness": "SWEET_LESS",
  "straw": "STRAW_YES"
}
```

### 장바구니 다음 예시

```json
{
  "step_id": 15,
  "action_type": "NEXT",
  "target_code": "BUTTON_ORDER",
  "action_data": {
    "items": [
      {
        "menu": "MENU_BLACK_SESAME_LATTE",
        "category": "NEW",
        "quantity": 2,
        "temperature": "TEMP_HOT",
        "size": "SIZE_LARGE",
        "paid_options": {},
        "sweetness": "SWEET_NORMAL",
        "straw": "STRAW_NO"
      }
    ]
  },
  "occurred_at": "2026-12-06T15:00:00+09:00"
}
```

## 8. 결과 화면 한국어 표시

`KioskCodeLabels`에 위 메뉴·옵션 코드의 한국어 이름을 등록했다. 미션 조건(`CART_ITEM`)이 틀렸을 때 결과 문장은 아래처럼 나온다.

- 메뉴를 담지 않음: `흑임자 라떼를 담지 않았어요`
- 유료 옵션이 다름: `샷 추가 2번 · 바닐라 시럽을 골랐어요`
- 무료 옵션이 다름/빠짐: `단맛 기본 · 빨대 선택 안 함을 골랐어요`

미션 조건의 `expected`에 쓸 수 있는 키: `temperature`(온도), `size`(사이즈), `quantity`(수량), `paid_options`(유료 옵션), `ice_amount`(얼음 양), `strength`(커피 농도), `sweetness`(단맛), `straw`(빨대).

## 9. 정한 사항 (2026-12-06)

- 레몬 슬라이스·꿀·흑임자 토핑·디카페인 샷은 시안에 가격이 없어 다른 유료 옵션과 같은 1개당 500원으로 정했다.
- 녹차 라떼·초코 라떼·유자차는 HOT·ICE 모두 가능하다. ICE 전용은 레몬에이드뿐이다.
- 유료·무료 옵션 클릭은 행동 기록 API로 보내지 않고 `action_data.items`에만 담는다.
- 디카페인 무료 옵션은 메뉴 코드표의 `FREE_COFFEE`대로 커피와 같은 화면(`CAFE_FREE_OPTION_COFFEE`)을 쓴다.
- 메뉴·카테고리·옵션 코드는 메뉴 코드표(xlsx)를 따른다(2026-12-07). 음료·신메뉴의 빨대 기본값은 받지 않기(`STRAW_NO`)다.

## 10. 백엔드 구현 체크리스트

- [x] 위 신규 `screen_code`를 AI 화면 정보/버튼 시드에 등록 (V17)
- [x] `KioskCodeLabels`에 신규 메뉴·옵션 한글 이름 등록
- [x] 카페 `action_data.items`(디카페인·유료·무료 옵션) 결과 판정 테스트 추가
- [ ] 신규 메뉴를 사용하는 미션을 만들 경우 `mission.target_data`의 정답 목록과 `conditions` 추가
- [ ] 프론트에서 카테고리 탭·유료/무료 옵션 클릭을 행동 API로 보내지 않는지 확인 (정한 사항: 옵션은 items에만 담음)
- [ ] Swagger 행동 기록 예시에 카페 신규 항목 추가
