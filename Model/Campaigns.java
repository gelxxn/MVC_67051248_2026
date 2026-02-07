package Model;

public class Campaigns {
    protected int Campaigns_ID;
    protected int Election_Year;
    protected String Electoral_District;

    public Campaigns(int id, int year, String district) {
        this.Campaigns_ID = id;
        this.Election_Year = year;
        this.Electoral_District = district;
    }

    public int getCampaigns_ID() {
        return Campaigns_ID;
    }

    public int getElection_Year() {
        return Election_Year;
    }

    public String getElectoral_District() {
        return Electoral_District;
    }
}