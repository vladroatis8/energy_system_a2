package ro.utcluj.ds.monitoring_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ro.utcluj.ds.monitoring_service.dto.MeasurementMessage;
import ro.utcluj.ds.monitoring_service.model.DeviceEntity;
import ro.utcluj.ds.monitoring_service.model.HourlyConsumptionEntity;
import ro.utcluj.ds.monitoring_service.repo.DeviceRepository;
import ro.utcluj.ds.monitoring_service.repo.HourlyConsumptionRepository;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class MonitoringService {

    private final DeviceRepository deviceRepository;
    private final HourlyConsumptionRepository hourlyConsumptionRepository;

    public MonitoringService(DeviceRepository deviceRepository,
                             HourlyConsumptionRepository hourlyConsumptionRepository) {
        this.deviceRepository = deviceRepository;
        this.hourlyConsumptionRepository = hourlyConsumptionRepository;
    }

    @Transactional
    public void processMeasurement(MeasurementMessage message) {
        UUID deviceId = message.getDeviceId();

        // 1. Ne asiguram ca device-ul exista in tabela devices
        deviceRepository.findById(deviceId)
                .orElseGet(() -> deviceRepository.save(new DeviceEntity(deviceId)));

        // 2. Determinam ora (trunchiem la inceput de ora)
        LocalDateTime ts = message.getTimestamp();
        LocalDateTime hourStart = ts.withMinute(0).withSecond(0).withNano(0);

        // 3. Cautam in hourly_consumption
        HourlyConsumptionEntity entity = hourlyConsumptionRepository
                .findByDeviceIdAndHour(deviceId, hourStart)
                .orElseGet(() -> new HourlyConsumptionEntity(deviceId, hourStart, 0.0));

        Double oldTotal = entity.getTotal() == null ? 0.0 : entity.getTotal();
        entity.setTotal(oldTotal + message.getMeasurementValue());

        // 4. Salvam
        hourlyConsumptionRepository.save(entity);
    }
}
