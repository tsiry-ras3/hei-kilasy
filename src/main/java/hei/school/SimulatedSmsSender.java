package hei.school;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/** Development SMS provider: writes messages to the application log. */
@Component
public class SimulatedSmsSender implements SmsSender {

    @Value("${kilasy.sms.simulate-failure:false}")
    private boolean simulateFailure;

    @Override
    public void send(String phoneNumber, String text) {
        if (simulateFailure) {
            throw new IllegalStateException("Panne SMS simulée");
        }
        System.out.printf("[SMS] %s : %s%n", phoneNumber, text);
    }
}
