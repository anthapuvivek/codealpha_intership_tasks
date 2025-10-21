public class User {
    String name;
    double balance;
    Portfolio portfolio;

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new Portfolio();
    }
}
