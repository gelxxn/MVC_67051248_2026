package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Promises {
    protected int Promises_ID;
    protected String Promises_Details;
    protected LocalDate date;
    protected String Promises_Status;
    private List<PromiseUpdates> updates = new ArrayList<>();

    public Promises(int id, String details, LocalDate date, String status) {
        this.Promises_ID = id;
        this.Promises_Details = details;
        this.date = date;
        this.Promises_Status = status;

    }

    public int getPromises_ID() {
        return Promises_ID;
    }

    public String getPromises_Details() {
        return Promises_Details;
    }

    public LocalDate getPromises_Date() {
        return date;
    }

    public String getPromises_Status() {
        return Promises_Status;
    }

    public List<PromiseUpdates> getUpdates() {
        return updates;
    }

    public void addUpdate(PromiseUpdates update) {
        updates.add(update);
    }

    public void setStatus(String status) {
        this.Promises_Status = status;
    }

    

    @Override
    public String toString() {
        return Promises_Details;
    }
}