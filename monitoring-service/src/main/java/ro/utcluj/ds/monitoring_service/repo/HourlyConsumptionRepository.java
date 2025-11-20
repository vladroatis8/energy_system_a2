package ro.utcluj.ds.monitoring_service.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.utcluj.ds.monitoring_service.model.HourlyConsumptionEntity;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface HourlyConsumptionRepository extends JpaRepository<HourlyConsumptionEntity, Long> {

    Optional<HourlyConsumptionEntity> findByDeviceIdAndHour(UUID deviceId, LocalDateTime hour);
}
