class TwitterAccount {
    private int id;
    private String handle;
    private String email;
    private int followers;
    private boolean verified;

    public void setId(int id) { 
	
	this.id = id; 
	}
    public void setHandle(String handle) {
		this.handle = handle; 
		}
    public void setEmail(String email) { 
	this.email = email;
	}
    public void setFollowers(int followers) { 
	this.followers = followers; 
	}
    public void setVerified(boolean verified) {
		this.verified = verified; 
		}

    public int getId() {
		return id;
		}
    public String getHandle() {
		return handle; 
		}
    public String getEmail() {
		return email; 
		}
    public int getFollowers() { 
	return followers; 
	}
    public boolean isVerified() {
		return verified; 
		}
}