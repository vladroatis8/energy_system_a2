package ro.utcluj.ds.monitoring_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.utcluj.ds.monitoring_service.model.DeviceEntity;

import java.util.UUID;

public interface DeviceRepository extends JpaRepository<DeviceEntity, UUID> {
}
