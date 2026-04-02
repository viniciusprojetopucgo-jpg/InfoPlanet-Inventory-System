package com.vinicius.catalogo_ti.repository;

import com.vinicius.catalogo_ti.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {
}