package hei.school;

/** Abstraction for sending an SMS so the provider can be replaced independently. */
public interface SmsSender {
    void send(String phoneNumber, String text);
}
