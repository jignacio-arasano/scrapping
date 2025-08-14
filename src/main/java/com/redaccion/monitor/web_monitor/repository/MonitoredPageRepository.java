package com.redaccion.monitor.web_monitor.repository;

import com.redaccion.monitor.web_monitor.model.MonitoredPage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MonitoredPageRepository extends JpaRepository<MonitoredPage, Long> {
    Optional<MonitoredPage> findByUrl(String url);
}
