package Model;

import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Database {
    private List<Politicians> politicians_List = new ArrayList<>();
    private List<Campaigns> campaigns_List = new ArrayList<>();
    private List<Promises> promises_List = new ArrayList<>();

    private Map<Integer, Integer> politician_Campaign = new HashMap<>();
    private Map<Integer, List<Integer>> politician_Promises = new HashMap<>();
    private Random random = new Random();

    public int generateID() {
        return 10_000_000 + random.nextInt(90_000_000);
    }

    public int generageYear() {
        return random.nextInt(2026 - 2022 + 1) + 2022;
    }

    public LocalDate generateDate() {
        LocalDate start = LocalDate.of(2024, 1, 1);
        LocalDate end = LocalDate.of(2026, 12, 31);

        long startDay = start.toEpochDay();
        long endDay = end.toEpochDay();

        long randomDay = ThreadLocalRandom.current()
                .nextLong(startDay, endDay + 1);

        return LocalDate.ofEpochDay(randomDay);
    }

    private static final String[] BASE_STATUSES = {
        "Not Started",
        "In Progress",
        "No Response"
    };

    private static List<String> statusPool = new ArrayList<>();

    public static String getRandomStatus() {
        if (statusPool.isEmpty()) {
            statusPool.addAll(
                List.of(BASE_STATUSES)
            );
            java.util.Collections.shuffle(statusPool);
        }

        return statusPool.remove(0);
    }


    public void create_politiciansSample() {
        Politicians p1 = new Politicians(generateID(),"Paetongtarn Shinawatra","Pheu Thai Party");
        Politicians p2 = new Politicians(generateID(),"Srettha Thavisin","Pheu Thai Party");
        Politicians p3 = new Politicians(generateID(),"Prayut Chan-o-cha","United Thai Nation Party");
        Politicians p4 = new Politicians(generateID(),"Anutin Charnvirakul","Bhumjaithai Party");
        Politicians p5 = new Politicians(generateID(),"Pita Limjaroenrat","People’s Party");

        Campaigns c1 = new Campaigns(generateID(), generageYear(), "Bangkok");
        Campaigns c2 = new Campaigns(generateID(), generageYear(), "Chiang Mai");
        Campaigns c3 = new Campaigns(generateID(), generageYear(), "Khon Kaen");
        Campaigns c4 = new Campaigns(generateID(), generageYear(), "Chonburi");
        Campaigns c5 = new Campaigns(generateID(), generageYear(), "Phuket");

        Promises pm1 = new Promises(generateID(),"The government will promote transparency and fight corruption at all levels.", generateDate(), getRandomStatus());
        Promises pm2 = new Promises(generateID(),"We will ensure equal rights and justice for every citizen.", generateDate(), getRandomStatus());
        Promises pm3 = new Promises(generateID(),"Education will be improved to prepare people for the future.", generateDate(), getRandomStatus());
        Promises pm4 = new Promises(generateID(),"The policy supports economic growth and job creation.", generateDate(), getRandomStatus());
        Promises pm5 = new Promises(generateID(),"Public healthcare will be accessible and affordable for all.", generateDate(), getRandomStatus());
        Promises pm6 = new Promises(generateID(),"We will protect the environment for future generations.", generateDate(), getRandomStatus());
        Promises pm7 = new Promises(generateID(),"The government will listen to people’s voices and needs.", generateDate(), getRandomStatus());
        Promises pm8 = new Promises(generateID(),"Digital technology will be used to improve public services.", generateDate(), getRandomStatus());
        Promises pm9 = new Promises(generateID(),"Social welfare programs will support vulnerable groups.", generateDate(), getRandomStatus());
        Promises pm10 = new Promises(generateID(),"Peace, stability, and national unity will be strengthened.", generateDate(), getRandomStatus());

        politicians_List.add(p1);
        politicians_List.add(p2);
        politicians_List.add(p3);
        politicians_List.add(p4);
        politicians_List.add(p5);
        
        campaigns_List.add(c1);
        campaigns_List.add(c2);
        campaigns_List.add(c3);
        campaigns_List.add(c4);
        campaigns_List.add(c5);

        promises_List.add(pm1);
        promises_List.add(pm2);
        promises_List.add(pm3);
        promises_List.add(pm4);
        promises_List.add(pm5);
        promises_List.add(pm6);
        promises_List.add(pm7);
        promises_List.add(pm8);
        promises_List.add(pm9);
        promises_List.add(pm10);

        politician_Campaign.put(p1.getPoliticians_ID(), c1.getCampaigns_ID());
        politician_Campaign.put(p2.getPoliticians_ID(), c2.getCampaigns_ID());
        politician_Campaign.put(p3.getPoliticians_ID(), c3.getCampaigns_ID());
        politician_Campaign.put(p4.getPoliticians_ID(), c4.getCampaigns_ID());
        politician_Campaign.put(p5.getPoliticians_ID(), c5.getCampaigns_ID());

        politician_Promises.put(
            p1.getPoliticians_ID(),
            List.of(pm1.getPromises_ID(), pm2.getPromises_ID())
        );

        politician_Promises.put(
            p2.getPoliticians_ID(),
            List.of(pm3.getPromises_ID(), pm4.getPromises_ID())
        );

        politician_Promises.put(
            p3.getPoliticians_ID(),
            List.of(pm5.getPromises_ID(), pm6.getPromises_ID())
        );

        politician_Promises.put(
            p4.getPoliticians_ID(),
            List.of(pm7.getPromises_ID(), pm8.getPromises_ID())
        );

        politician_Promises.put(
            p5.getPoliticians_ID(),
            List.of(pm9.getPromises_ID(), pm10.getPromises_ID())
        );

    }

    public List<Politicians> getPoliticians_List() {
        return politicians_List;
    }

    public List<Campaigns> getCampaigns_List() {
        return campaigns_List;
    }

    public List<Promises> getPromises_List() {
        return promises_List;
    }

    public Map<Integer, Integer> getPolitician_Campaign() {
        return politician_Campaign;
    }

    public Map<Integer, List<Integer>> getPolitician_Promises() {
        return politician_Promises;
    }
}