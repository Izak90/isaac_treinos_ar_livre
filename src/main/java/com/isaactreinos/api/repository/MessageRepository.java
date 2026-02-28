package com.isaactreinos.api.repository;

import com.isaactreinos.api.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    // Class messages
    List<Message> findByClassEntityIdOrderBySentAtDesc(Long classId);

    // Private messages
    List<Message> findBySenderIdAndRecipientIdOrRecipientIdAndSenderIdOrderBySentAtDesc(
            Long senderId, Long recipientId1, Long recipientId2, Long senderId2);

    @Query("SELECT m FROM Message m WHERE m.readAt IS NULL AND m.recipient.id = ?1 AND m.sender.id != ?1")
    List<Message> findUnreadPrivateMessages(Long recipientId);
}
