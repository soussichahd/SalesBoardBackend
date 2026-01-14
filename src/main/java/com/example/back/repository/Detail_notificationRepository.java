package com.example.back.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.back.table.*;

public interface Detail_notificationRepository  extends JpaRepository<Detail_Notification, Long> {
      List<Detail_Notification> findByIdNotification(Long id);
       void deleteByIdProduitAndIdNotification(Long idProduit, Long idNotification);
}
