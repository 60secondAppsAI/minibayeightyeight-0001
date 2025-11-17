package com.minibayeightyeight.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayeightyeight.domain.Notification;
import com.minibayeightyeight.dto.NotificationDTO;
import com.minibayeightyeight.dto.NotificationSearchDTO;
import com.minibayeightyeight.dto.NotificationPageDTO;
import com.minibayeightyeight.dto.NotificationConvertCriteriaDTO;
import com.minibayeightyeight.service.GenericService;
import com.minibayeightyeight.dto.common.RequestDTO;
import com.minibayeightyeight.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface NotificationService extends GenericService<Notification, Integer> {

	List<Notification> findAll();

	ResultDTO addNotification(NotificationDTO notificationDTO, RequestDTO requestDTO);

	ResultDTO updateNotification(NotificationDTO notificationDTO, RequestDTO requestDTO);

    Page<Notification> getAllNotifications(Pageable pageable);

    Page<Notification> getAllNotifications(Specification<Notification> spec, Pageable pageable);

	ResponseEntity<NotificationPageDTO> getNotifications(NotificationSearchDTO notificationSearchDTO);
	
	List<NotificationDTO> convertNotificationsToNotificationDTOs(List<Notification> notifications, NotificationConvertCriteriaDTO convertCriteria);

	NotificationDTO getNotificationDTOById(Integer notificationId);



	
}
