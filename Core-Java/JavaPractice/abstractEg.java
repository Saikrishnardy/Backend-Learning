

abstract class Notification {
    abstract void send(String message);

    void showStatus() {
        System.out.println("Notification process completed"+this );
    }
}

public class abstractEg {
    public static void main(String[] args) {

        Notification email = new Notification() {
            public void send(String message) {
                System.out.println("Email sent: " + message);

            }

        };
        Notification sms = new Notification() {
            public void send(String message) {
                System.out.println("sms sent: " + message);

            }

        };
        Notification whatsapp = new Notification() {
            public void send(String message) {
                System.out.println("WhatsApp sent: " + message);

            }

        };
        email.send("Hello Sai");
        email.showStatus();
        sms.send("Hello Sai");
        sms.showStatus();
        whatsapp.send("Hello Sai");
        whatsapp.showStatus();
    }
}
