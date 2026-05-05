package edu.sjsu.cmpe172.advising.repository;

import edu.sjsu.cmpe172.advising.model.AvailabilitySlot;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SlotRepository {

    private final JdbcTemplate jdbc;

    public SlotRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<AvailabilitySlot> mapper = (rs, rowNum) -> {
        AvailabilitySlot s = new AvailabilitySlot();
        s.setSlotId(rs.getLong("slot_id"));
        s.setAdvisorId(rs.getLong("advisor_id"));
        s.setAdvisorName(rs.getString("advisor_name"));
        s.setDepartment(rs.getString("department"));
        s.setStartTime(rs.getString("start_time"));
        s.setEndTime(rs.getString("end_time"));
        s.setAvailable(rs.getInt("is_available") == 1);
        return s;
    };

    /** All available (open) slots joined with advisor name */
    public List<AvailabilitySlot> findAvailable() {
        String sql = """
                SELECT sl.slot_id, sl.advisor_id, sl.start_time, sl.end_time, sl.is_available,
                       u.name AS advisor_name, a.department
                FROM   availability_slots sl
                JOIN   advisors a ON sl.advisor_id = a.advisor_id
                JOIN   users    u ON a.user_id      = u.user_id
                WHERE  sl.is_available = 1
                ORDER  BY sl.start_time
                """;
        return jdbc.query(sql, mapper);
    }

    /** Single slot by id */
    public AvailabilitySlot findById(Long slotId) {
        String sql = """
                SELECT sl.slot_id, sl.advisor_id, sl.start_time, sl.end_time, sl.is_available,
                       u.name AS advisor_name, a.department
                FROM   availability_slots sl
                JOIN   advisors a ON sl.advisor_id = a.advisor_id
                JOIN   users    u ON a.user_id      = u.user_id
                WHERE  sl.slot_id = ?
                """;
        return jdbc.queryForObject(sql, mapper, slotId);
    }

    /** Mark slot as taken after booking */
    public void markUnavailable(Long slotId) {
        jdbc.update("UPDATE availability_slots SET is_available = 0 WHERE slot_id = ?", slotId);
    }
}
