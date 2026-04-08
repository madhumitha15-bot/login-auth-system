public class Main {
    public static void main(String[] args) throws InterruptedException {
        LoginService service = new LoginService();

        String username = "admin";
        String password = "1234";

        if(service.validateLogin(username, password)) {
            System.out.println("Login Successful ✅");
        } else {
            System.out.println("Login Failed ❌");
        }

        // keep container running
        Thread.sleep(600000); // 10 minutes
    }
}