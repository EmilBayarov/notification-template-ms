package org.example.notificationtemplatems.repository;

import org.example.notificationtemplatems.model.entity.NotificationTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;
import java.util.UUID;

public interface TemplateRepository extends MongoRepository<NotificationTemplate, UUID> {
    Optional<NotificationTemplate> findByCode(String code);
}
