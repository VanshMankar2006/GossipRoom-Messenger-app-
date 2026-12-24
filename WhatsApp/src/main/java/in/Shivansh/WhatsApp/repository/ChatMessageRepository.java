package in.Shivansh.WhatsApp.repository;

import in.Shivansh.WhatsApp.entity.ChatMessage;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage,Long> {

    @Query("SELECT m FROM ChatMessage m WHERE((m.sender=:me and m.receiver=:peer)"+
            "or(m.sender=:peer and m.receiver=:me)) and m.id <:before ORDER BY m.id DESC")
    List<ChatMessage>history(@Param("me") String me,
                             @Param("peer") String peer,
                             @Param("before") long before,
                             Pageable page);


    @Query("""
        SELECT m FROM ChatMessage m
        WHERE m.id IN (
            SELECT MAX(c.id)
            FROM ChatMessage c
            WHERE c.sender = :me OR c.receiver = :me
            GROUP BY CASE
                WHEN c.sender = :me THEN c.receiver
                ELSE c.sender
            END
        )
        ORDER BY m.id DESC
        """)
    List<ChatMessage> conversations(@Param("me") String me);


}
