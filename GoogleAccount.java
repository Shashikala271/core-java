
class GoogleAccount {
    private int id;
    private String email;
    private String recoveryEmail;
    private long storageUsed;
    private boolean twoFactorEnabled;

    public void setId(int id) { this.id = id; }
    public void setEmail(String email) { this.email = email; }
    public void setRecoveryEmail(String recoveryEmail) { this.recoveryEmail = recoveryEmail; }
    public void setStorageUsed(long storageUsed) { this.storageUsed = storageUsed; }
    public void setTwoFactorEnabled(boolean twoFactorEnabled) { this.twoFactorEnabled = twoFactorEnabled; }

    public int getId() { return id; }
    public String getEmail() { return email; }
    public String getRecoveryEmail() { return recoveryEmail; }
    public long getStorageUsed() { return storageUsed; }
    public boolean isTwoFactorEnabled() { return twoFactorEnabled; }
}