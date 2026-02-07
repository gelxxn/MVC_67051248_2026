package Controller;

import Model.*;
import java.util.*;

public class Manage {

    private Database db;

    public Manage() {
        db = new Database();
        db.create_politiciansSample();
    }

    public List<Politicians> getPoliticians() {
        return db.getPoliticians_List();
    }

    public Politicians getPoliticianById(int id) {
        return db.getPoliticians_List()
                .stream()
                .filter(p -> p.getPoliticians_ID() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Promises> getPromisesByPolitician(int politicianId) {

        List<Promises> result = new ArrayList<>();

        Map<Integer, List<Integer>> relation =
                db.getPolitician_Promises();

        List<Integer> promiseIds = relation.get(politicianId);

        if (promiseIds == null) return result;

        for (Integer id : promiseIds) {
            Promises p = getPromiseById(id);
            if (p != null) result.add(p);
        }

        return result;
    }

    public Promises getPromiseById(int promiseId) {
        return db.getPromises_List()
                .stream()
                .filter(p -> p.getPromises_ID() == promiseId)
                .findFirst()
                .orElse(null);
    }

    public List<Promises> getAllPromisesSortedByDate() {

        List<Promises> list =
                new ArrayList<>(db.getPromises_List());

        list.sort(Comparator.comparing(
                Promises::getPromises_Date));

        return list;
    }


    public Campaigns getCampaignByPolitician(int politicianId) {

        Map<Integer, Integer> relation =
                db.getPolitician_Campaign();

        Integer campaignId = relation.get(politicianId);

        if (campaignId == null) return null;

        return db.getCampaigns_List()
                .stream()
                .filter(c -> c.getCampaigns_ID() == campaignId)
                .findFirst()
                .orElse(null);
    }

    public void addPromiseUpdate(
            int promiseId,
            PromiseUpdates update
    ) {
        Promises promise = getPromiseById(promiseId);

        if (promise != null) {
            promise.addUpdate(update);
        }
    }
}
