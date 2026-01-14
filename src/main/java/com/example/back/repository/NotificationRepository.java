package com.example.back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.back.table.Notification;



public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByIdAdmin(Long id_admin);


}
