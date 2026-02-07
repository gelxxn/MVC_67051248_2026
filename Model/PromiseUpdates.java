package Model;

import java.time.LocalDate;

public class PromiseUpdates {

    private int update_ID;
    private String progressDetails;
    private LocalDate updateDate;

    public PromiseUpdates(int id, String details, LocalDate date) {
        this.update_ID = id;
        this.progressDetails = details;
        this.updateDate = date;
    }

    public int getUpdate_ID() {
        return update_ID;
    }

    public String getProgressDetails() {
        return progressDetails;
    }

    public LocalDate getUpdateDate() {
        return updateDate;
    }

    public void setProgressDetails(String progressDetails) {
        this.progressDetails = progressDetails;
    }

    public void setUpdateDate(LocalDate updateDate) {
        this.updateDate = updateDate;
    }

    @Override
    public String toString() {
        return updateDate + " - " + progressDetails;
    }
}