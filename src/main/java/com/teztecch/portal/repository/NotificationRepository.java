
package com.teztecch.portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teztecch.portal.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Integer> {

    List<Notification> findByUserIdOrderByCreatedAtDesc(Integer userId);

    List<Notification> findByUserIdAndIsReadFalse(Integer userId);

    long countByUserIdAndIsReadFalse(Integer userId);
}
