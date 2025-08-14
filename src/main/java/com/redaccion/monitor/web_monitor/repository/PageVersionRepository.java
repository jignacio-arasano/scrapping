package com.redaccion.monitor.web_monitor.repository;

import com.redaccion.monitor.web_monitor.model.PageVersion;
import com.redaccion.monitor.web_monitor.model.MonitoredPage;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface PageVersionRepository extends JpaRepository<PageVersion, Long> {
    List<PageVersion> findByPageOrderByCreatedAtDesc(MonitoredPage page);
    @Modifying
    @Transactional
    int deleteByPage(MonitoredPage page);
}
