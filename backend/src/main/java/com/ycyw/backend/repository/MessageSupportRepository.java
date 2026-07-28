package com.ycyw.backend.repository;

import com.ycyw.backend.model.MessageSupport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageSupportRepository extends JpaRepository<MessageSupport, Long> {

    List<MessageSupport> findByConversationIdOrderByDateEnvoiAsc(Long conversationId);
}
