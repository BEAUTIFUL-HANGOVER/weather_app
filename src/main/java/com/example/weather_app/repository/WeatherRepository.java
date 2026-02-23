package com.example.weather_app.repository;

import com.example.weather_app.dto.WeatherResponse;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@Repository
public class WeatherRepository {
    private final NamedParameterJdbcTemplate namedJdbc;
    public WeatherRepository(NamedParameterJdbcTemplate namedJdbc) {
        this.namedJdbc = namedJdbc;
    }

    public int insertWeatherLog(String city, String title, LocalDate todayDate, String todayTelop,
                                String tomorrowTelop, String description) {
        String sql = """
        insert into weather_log
        (city, title, today_date, today_telop, tomorrow_telop, description)
        values (:city, :title, :todayDate, :todayTelop, :tomorrowTelop, :description)
        """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("city", city)
                .addValue("title", title)
                .addValue("todayDate", todayDate)
                .addValue("todayTelop", todayTelop)
                .addValue("tomorrowTelop", tomorrowTelop)
                .addValue("description", description);

        return namedJdbc.update(sql, params);
    }

    public List<WeatherResponse> selectWeatherLog (String cityCode) {
        String sql = """
        
                select id, city, title, today_date, today_telop, tomorrow_telop, description, created_at
        from weather_log
        where city = :city
        order by created_at desc
        """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("city", cityCode);

        return namedJdbc.query(sql, params, (rs, rowNum) ->
                new WeatherResponse(
                        rs.getLong("id"),
                        rs.getString("city"),
                        rs.getString("title"),
                        rs.getDate("today_date").toLocalDate(),
                        rs.getString("today_telop"),
                        rs.getString("tomorrow_telop"),
                        rs.getString("description"),
                        rs.getObject("created_at", OffsetDateTime.class)
                )
        );
    }

    public void deleteWeatherLog (Long id) {
        String sql = """
                delete from weather_log where id = :id
                """;

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);

        namedJdbc.update(sql, params);
    }
}
