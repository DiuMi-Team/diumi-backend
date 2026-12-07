package com.diumi.backend.migration;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.Test;

class FlywayMigrationTest {
    private static final String URL =
            "jdbc:h2:mem:flyway_migration;MODE=MySQL;DB_CLOSE_DELAY=-1;DATABASE_TO_LOWER=TRUE";

    @Test
    void appliesAllMigrationsAndSeedsCafeAndFastFood() throws Exception {
        Flyway flyway = Flyway.configure()
                .dataSource(URL, "sa", "")
                .locations("classpath:db/migration")
                .load();

        flyway.migrate();

        try (Connection connection = DriverManager.getConnection(URL, "sa", "")) {
            assertThat(count(connection, "SELECT COUNT(*) FROM flyway_schema_history "
                    + "WHERE success = TRUE AND version IS NOT NULL"))
                    .isEqualTo(17);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM ai_guide_rule WHERE scenario_type = 'CAFE'"))
                    .isEqualTo(43);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM ai_guide_rule WHERE scenario_type = 'FAST_FOOD'"))
                    .isEqualTo(100);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM scenario_step WHERE scenario_id = 1"))
                    .isEqualTo(9);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM scenario_step WHERE scenario_id = 2"))
                    .isEqualTo(9);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM mission_step_guide"))
                    .isEqualTo(36);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM mission WHERE scenario_id = 2 AND is_active = TRUE"))
                    .isEqualTo(2);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM ai_screen_context WHERE scenario_type = 'CAFE'"))
                    .isEqualTo(27);
            assertThat(count(connection,
                    "SELECT COUNT(*) FROM ai_screen_context WHERE scenario_type = 'FAST_FOOD'"))
                    .isEqualTo(32);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button"))
                    .isEqualTo(288);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'FAST_FOOD' "
                    + "AND screen_code LIKE 'FASTFOOD_MENU_%'"))
                    .isEqualTo(6);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'FAST_FOOD' "
                    + "AND screen_code LIKE 'FASTFOOD_OPTION_%'"))
                    .isEqualTo(11);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button "
                    + "WHERE screen_id = 1217 AND label IN "
                    + "('윙 2조각', '휠레 2조각', '다리 1조각', '순살치킨')"))
                    .isEqualTo(4);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button "
                    + "WHERE screen_id = 1220 AND label IN "
                    + "('소프트콘', '선데이', '쿠키 선데이', '초코 선데이')"))
                    .isEqualTo(4);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button b "
                    + "JOIN ai_screen_context c ON c.screen_id = b.screen_id "
                    + "WHERE c.scenario_type = 'FAST_FOOD' "
                    + "AND c.screen_code = 'FASTFOOD_MENU_SIDE' "
                    + "AND b.button_code = 'SIDE_SEASONED_FRIES'"))
                    .isEqualTo(1);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button "
                    + "WHERE screen_id = 1215 AND ("
                    + "(button_code = 'MENU_BULGOGI_BURGER' AND label = '불고기버거') OR "
                    + "(button_code = 'MENU_CHEESE_BURGER' AND label = '치즈버거') OR "
                    + "(button_code = 'MENU_CHICKEN_BURGER' AND label = '치킨버거') OR "
                    + "(button_code = 'MENU_SPICY_BURGER' AND label = '매운버거'))"))
                    .isEqualTo(4);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button "
                    + "WHERE screen_id IN (1215, 1216) AND label LIKE '리아%'")).isZero();
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'CAFE' AND screen_code LIKE 'CAFE_MENU_%'"))
                    .isEqualTo(4);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'CAFE' AND screen_code LIKE 'CAFE_OPTION_%'"))
                    .isEqualTo(5);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'CAFE' AND screen_code LIKE 'CAFE_PAID_OPTION_%'"))
                    .isEqualTo(4);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context "
                    + "WHERE scenario_type = 'CAFE' AND screen_code LIKE 'CAFE_FREE_OPTION_%'"))
                    .isEqualTo(2);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_context c "
                    + "WHERE c.scenario_type = 'CAFE' AND c.screen_code LIKE 'CAFE_%' "
                    + "AND NOT EXISTS (SELECT 1 FROM ai_screen_button b WHERE b.screen_id = c.screen_id)"))
                    .isEqualTo(0);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button b "
                    + "JOIN ai_screen_context c ON c.screen_id = b.screen_id "
                    + "WHERE c.scenario_type = 'CAFE' AND c.screen_code = 'CAFE_MENU_DECAF' "
                    + "AND b.button_code = 'MENU_DECAF_AMERICANO'"))
                    .isEqualTo(1);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button b "
                    + "JOIN ai_screen_context c ON c.screen_id = b.screen_id "
                    + "WHERE c.scenario_type = 'CAFE' AND c.screen_code = 'CAFE_OPTION_ICE_ONLY' "
                    + "AND b.button_code = 'TEMP_HOT'"))
                    .isEqualTo(0);
            assertThat(count(connection, "SELECT COUNT(*) FROM ai_screen_button b "
                    + "JOIN ai_screen_context c ON c.screen_id = b.screen_id "
                    + "WHERE c.scenario_type = 'CAFE' AND c.screen_code = 'SELECT_ORDER_TYPE' "
                    + "AND b.label = '매장에서 먹어요' AND b.button_code = 'ORDER_EAT_IN'"))
                    .isEqualTo(1);
            assertThat(count(connection, "SELECT COUNT(*) FROM mission "
                    + "WHERE CAST(target_data AS VARCHAR) LIKE '%MEAL_LARGE_SET%'"))
                    .isEqualTo(0);
            assertThat(count(connection, "SELECT COUNT(*) FROM mission_step_guide "
                    + "WHERE (guide_message LIKE '%담기를 눌러%' AND guide_message NOT LIKE '%장바구니 담기%') OR guide_message LIKE '%건너뛰기%' "
                    + "OR guide_message LIKE '%주문하러 가기%'"))
                    .isEqualTo(0);
            assertThat(count(connection, "SELECT COUNT(*) FROM mission_step_guide"))
                    .isEqualTo(36);
        }
    }

    private long count(Connection connection, String sql) throws Exception {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            resultSet.next();
            return resultSet.getLong(1);
        }
    }
}
