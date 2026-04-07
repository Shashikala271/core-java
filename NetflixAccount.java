class NetflixAccount {
    private int id;
    private String email;
    private String plan;
    private int profiles;
    private boolean autoRenew;

    public void setId(int id) {
		this.id = id;
		}
    public void setEmail(String email) {
		this.email = email; 
		}
    public void setPlan(String plan) { 
	this.plan = plan;
	}
    public void setProfiles(int profiles) {
		this.profiles = profiles;
		}
    public void setAutoRenew(boolean autoRenew) {
		this.autoRenew = autoRenew;
		}

    public int getId() { 
	return id; 
	}
    public String getEmail() { 
	return email; 
	}
    public String getPlan() {
		return plan; 
		}
    public int getProfiles() { 
	return profiles; 
	}
    public boolean isAutoRenew() {
		return autoRenew;
		}
}