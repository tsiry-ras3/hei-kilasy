package hei.school;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.inOrder;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.InOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class SubmissionControllerTest {

    @Test
    void smsFailureDoesNotPreventGradePublication() {
        JdbcTemplate jdbc = mock(JdbcTemplate.class);
        JavaMailSender mail = mock(JavaMailSender.class);
        SmsSender sms = (phone, text) -> {
            throw new IllegalStateException("Panne simulée");
        };
        SubmissionController controller = new SubmissionController();
        setField(controller, "jdbcTemplate", jdbc);
        setField(controller, "mailSender", mail);
        setField(controller, "smsSender", sms);

        Map<String, Object> submission = new HashMap<>();
        submission.put("max_points", new BigDecimal("20"));
        submission.put("deadline", Date.valueOf("2027-01-15"));
        submission.put("submitted_at", Timestamp.valueOf(LocalDateTime.parse("2027-01-16T12:00:00")));
        submission.put("full_name", "Alice");
        submission.put("title", "Tri à bulles");
        submission.put("email", "alice@example.test");
        submission.put("phone", "+261 34 00 000 00");
        when(jdbc.queryForList(anyString(), eq(42L))).thenReturn(List.of(submission));

        ResponseEntity<?> response = controller.grade(42L, Map.of("points", 16));

        assertEquals(200, response.getStatusCode().value());
        @SuppressWarnings("unchecked")
        Map<String, Object> result = (Map<String, Object>) response.getBody();
        assertEquals(new BigDecimal("14.4"), result.get("grade"));
        InOrder order = inOrder(jdbc, mail);
        order.verify(jdbc).update(anyString(), eq(16.0), eq(null), eq(42L));
        order.verify(mail).send(any(SimpleMailMessage.class));
        verify(jdbc).update(anyString(), eq(16.0), eq(null), eq(42L));
    }

    private static void setField(Object target, String name, Object value) {
        try {
            var field = SubmissionController.class.getDeclaredField(name);
            field.setAccessible(true);
            field.set(target, value);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }
}
