package Application.dto;

public class EmailRequest {
    private String email;
    private String subject;
    private String text;

    public EmailRequest(String email, String subject, String text) {
        this.email = email;
        this.subject = subject;
        this.text = text;
    }

    public EmailRequest() {}

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
