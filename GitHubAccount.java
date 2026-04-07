
class GitHubAccount {
    private int id;
    private String username;
    private String email;
    private int repositories;
    private int followers;
public void setId(int id) { 
this.id = id; 
}
    public void setUsername(String username) {
		this.username = username; 
		}
    public void setEmail(String email) { 
	this.email = email; 
	}
    public void setRepositories(int repositories) { 
	this.repositories = repositories;
	}
    public void setFollowers(int followers) { 
	this.followers = followers; }

    public int getId() { 
	return id; 
	}
    public String getUsername() { 
	return username;
	}
    public String getEmail() {
		return email; 
		}
    public int getRepositories() { 
	return repositories; 
	}
    public int getFollowers() { 
	return followers; 
	}
}