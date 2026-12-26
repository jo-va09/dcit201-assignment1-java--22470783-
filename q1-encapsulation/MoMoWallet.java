public class MoMoWallet {

    // Private fields
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    // Daily withdrawal limit
    public static final double DAILY_LIMIT = 5000.0;
    }