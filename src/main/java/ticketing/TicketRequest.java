package ticketing;

public class TicketRequest {
    private final Event event;
    private final int quantity;
    private final boolean vip;
    private final boolean newsletter;
    private final boolean student;
    private final boolean senior;
    private final boolean employee;
    private final boolean promo;
    private final String season;
    private final String email;

    private TicketRequest(Builder builder) {
        this.event = builder.event;
        this.quantity = builder.quantity;
        this.vip = builder.vip;
        this.newsletter = builder.newsletter;
        this.student = builder.student;
        this.senior = builder.senior;
        this.employee = builder.employee;
        this.promo = builder.promo;
        this.season = builder.season;
        this.email = builder.email;
    }

    public Event getEvent() { return event; }
    public int getQuantity() { return quantity; }
    public boolean isVip() { return vip; }
    public boolean isNewsletter() { return newsletter; }
    public boolean isStudent() { return student; }
    public boolean isSenior() { return senior; }
    public boolean isEmployee() { return employee; }
    public boolean isPromo() { return promo; }
    public String getSeason() { return season; }
    public String getEmail() { return email; }

    public static class Builder {
        private Event event;
        private int quantity;
        private boolean vip;
        private boolean newsletter;
        private boolean student;
        private boolean senior;
        private boolean employee;
        private boolean promo;
        private String season;
        private String email;

        public Builder event(Event event) {
            this.event = event;
            return this;
        }

        public Builder quantity(int quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder vip(boolean vip) {
            this.vip = vip;
            return this;
        }

        public Builder newsletter(boolean newsletter) {
            this.newsletter = newsletter;
            return this;
        }

        public Builder student(boolean student) {
            this.student = student;
            return this;
        }

        public Builder senior(boolean senior) {
            this.senior = senior;
            return this;
        }

        public Builder employee(boolean employee) {
            this.employee = employee;
            return this;
        }

        public Builder promo(boolean promo) {
            this.promo = promo;
            return this;
        }

        public Builder season(String season) {
            this.season = season;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public TicketRequest build() {
            return new TicketRequest(this);
        }
    }
}

