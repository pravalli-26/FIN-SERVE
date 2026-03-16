public class ServiceRequest {

    String accountNumber;
    String request;
    String status;

    public ServiceRequest(String accountNumber, String request) {
        this.accountNumber = accountNumber;
        this.request = request;
        this.status = "Pending";
    }

    public void resolve() {
        status = "Resolved";
    }

    public String toString() {
        return "Account: " + accountNumber + " | Request: " + request + " | Status: " + status;
    }
}