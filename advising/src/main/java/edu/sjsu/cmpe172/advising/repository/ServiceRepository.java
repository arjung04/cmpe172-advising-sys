package edu.sjsu.cmpe172.advising.repository;

import edu.sjsu.cmpe172.advising.model.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ServiceRepository {

    private final JdbcTemplate jdbc;

    public ServiceRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    private final RowMapper<Service> mapper = (rs, rowNum) -> {
        Service s = new Service();
        s.setServiceId(rs.getLong("service_id"));
        s.setName(rs.getString("name"));
        s.setDescription(rs.getString("description"));
        s.setDurationMin(rs.getInt("duration_min"));
        return s;
    };

    public List<Service> findAll() {
        return jdbc.query("SELECT * FROM services ORDER BY service_id", mapper);
    }

    public Service findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM services WHERE service_id = ?", mapper, id);
    }
}
