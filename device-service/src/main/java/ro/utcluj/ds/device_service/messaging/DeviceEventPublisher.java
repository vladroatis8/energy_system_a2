package ro.utcluj.ds.device_service.messaging;

import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import static ro.utcluj.ds.device_service.config.RabbitConfig.SYNC_QUEUE;

@Service
public class DeviceEventPublisher {

    private final AmqpTemplate amqpTemplate;

    public DeviceEventPublisher(AmqpTemplate amqpTemplate) {
        this.amqpTemplate = amqpTemplate;
    }

    public void publishDeviceCreated(DeviceCreatedEvent event) {
        amqpTemplate.convertAndSend(SYNC_QUEUE, event);
        System.out.println("📤 Publicat eveniment CREATED pentru device ID: " + event.getId());
    }

    public void publishDeviceDeleted(DeviceDeletedEvent event) {
        amqpTemplate.convertAndSend(SYNC_QUEUE, event);
        System.out.println("📤 Publicat eveniment DELETED pentru device ID: " + event.getId());
    }
}