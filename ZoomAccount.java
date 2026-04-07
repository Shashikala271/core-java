

class ZoomAccount {
    private int id; private String email; private int meetings;
    private boolean isHost; private String plan;

    public void setId(int id){this.id=id;}
    public void setEmail(String email){this.email=email;}
    public void setMeetings(int meetings){this.meetings=meetings;}
    public void setHost(boolean isHost){this.isHost=isHost;}
    public void setPlan(String plan){this.plan=plan;}

    public int getId(){return id;}
    public String getEmail(){return email;}
    public int getMeetings(){return meetings;}
    public boolean isHost(){return isHost;}
    public String getPlan(){return plan;}
}