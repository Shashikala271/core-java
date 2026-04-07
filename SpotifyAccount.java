class SpotifyAccount {
    private int id;
    private String username;
    private String email;
    private String subscriptionType;
    private int playlists;

    public void setId(int id) { 
	this.id = id; 
	}
    public void setUsername(String username) { 
	this.username = username; 
	}
    public void setEmail(String email) { 
	this.email = email; 
	}
    public void setSubscriptionType(String subscriptionType) { 
	this.subscriptionType = subscriptionType; 
	}
    public void setPlaylists(int playlists) { 
	this.playlists = playlists; 
	}

    public int getId() { 
	return id; 
	}
    public String getUsername() {
		return username; 
		}
    public String getEmail() { 
	return email;
	}
    public String getSubscriptionType() { 
	return subscriptionType; 
	}
    public int getPlaylists() { 
	return playlists; 
	
	}
}