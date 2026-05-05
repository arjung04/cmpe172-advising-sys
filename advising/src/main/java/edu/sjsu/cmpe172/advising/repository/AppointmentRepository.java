package edu.sjsu.cmpe172.advising.repository;

import edu.sjsu.cmpe172.advising.model.Appointment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AppointmentRepository {

    private final JdbcTemplate jdbc;

    public AppointmentRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Appointment> mapper = (rs, rowNum) -> {
        Appointment a = new Appointment();
        a.setAppointmentId(rs.getLong("appointment_id"));
        a.setStudentId(rs.getLong("student_id"));
        a.setSlotId(rs.getLong("slot_id"));
        a.setServiceId(rs.getLong("service_id"));
        a.setStatus(rs.getString("status"));
        a.setBookedAt(rs.getString("booked_at"));
        a.setStudentName(rs.getString("student_name"));
        a.setAdvisorName(rs.getString("advisor_name"));
        a.setStartTime(rs.getString("start_time"));
        a.setEndTime(rs.getString("end_time"));
        a.setServiceName(rs.getString("service_name"));
        return a;
    };

    private static final String JOIN_SQL = """
            SELECT ap.appointment_id, ap.student_id, ap.slot_id, ap.service_id,
                   ap.status, ap.booked_at,
                   su.name  AS student_name,
                   au.name  AS advisor_name,
                   sl.start_time, sl.end_time,
                   sv.name  AS service_name
            FROM   appointments ap
            JOIN   students st  ON ap.student_id = st.student_id
            JOIN   users    su  ON st.user_id     = su.user_id
            JOIN   availability_slots sl ON ap.slot_id    = sl.slot_id
            JOIN   advisors ad  ON sl.advisor_id  = ad.advisor_id
            JOIN   users    au  ON ad.user_id      = au.user_id
            JOIN   services sv  ON ap.service_id  = sv.service_id
            """;

    public List<Appointment> findAll() {
        return jdbc.query(JOIN_SQL + " ORDER BY ap.booked_at DESC", mapper);
    }

    public Appointment findById(Long id) {
        return jdbc.queryForObject(JOIN_SQL + " WHERE ap.appointment_id = ?", mapper, id);
    }

    /** Insert new appointment and return the generated id */
    public Long save(Long studentId, Long slotId, Long serviceId) {
        jdbc.update("""
                INSERT INTO appointments (student_id, slot_id, service_id, status)
                VALUES (?, ?, ?, 'confirmed')
                """, studentId, slotId, serviceId);
        return jdbc.queryForObject("SELECT last_insert_rowid()", Long.class);
    }
}
