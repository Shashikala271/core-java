class Graveyard {

   private int graveId;
    private String graveName;
    private String location;
   private int capacity;
   private boolean isMaintained;

    public int getGraveId() {
        return graveId;
    }

    public void setGraveId(int graveId) {
        this.graveId = graveId;
    }

    public String getGraveName() {
        return graveName;
    }

    public void setGraveName(String graveName) {
        this.graveName = graveName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isMaintained() {
        return isMaintained;
    }

    public void setMaintained(boolean isMaintained) {
        this.isMaintained = isMaintained;
    }
}