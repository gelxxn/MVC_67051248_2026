package Model;

public class Politicians {
    protected int Politicians_ID;
    protected String Politicians_Name;
    protected String Party;

    public Politicians(int id, String name, String party) {
        this.Politicians_ID = id;
        this.Politicians_Name = name;
        this.Party = party;
    }

    public int getPoliticians_ID() {
        return Politicians_ID;
    }

    public String getPoliticians_Name() {
        return Politicians_Name;
    }

    public String getParty() {
        return Party;
    }

    @Override
    public String toString() {
        return getPoliticians_Name() + " --- (" + getParty() + ")";
    }
}
