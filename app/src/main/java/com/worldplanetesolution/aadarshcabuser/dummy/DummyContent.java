package com.worldplanetesolution.aadarshcabuser.dummy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Helper class for providing sample content for user interfaces created by
 * Android template wizards.
 * <p>
 */
public class DummyContent {

    /**
     * An array of sample (dummy) items.
     */
    public static final List<DummyItem> ITEMS = new ArrayList<DummyItem>();

    /**
     * A map of sample (dummy) items, by ID.
     */
    public static final Map<String, DummyItem> ITEM_MAP = new HashMap<String, DummyItem>();

    private static final int COUNT = 5;


    // Add some data items.

    static {
        // Add 3 sample items.
        addItem(new DummyItem("1", "Office/Training Timings",
                "1) Office time  morning 8:30 AM to 8 PM The third class will start on 30th and Sunday. Traffic signal rules will be taught. Information about the maintenance of the train will be given.\n\n2) Training on light night driving is given every Friday.\n\n3) Theory Class morning 9:30 AM to 11:30 o'clock. (every Sunday)\n\n4) Training time: Morning 6:30 AM to 8:30 PM hours will be of 1 hour. (5km / day)"));
        addItem(new DummyItem("2", "Documents For Registration",
                "1)One of the School Living, Diploma of XII / Birth date certificate,PAN cards.\n\n2) One of the Address Claim, Votting Card, Aadhaar card, L.I.C Policy, Electric Bill, V.S.N.L , Bill, Passport.\n\n3) Photo: 5 Passport size photo.\n\n4) Rent letter for the resident.\n\n5) Marriage certificates are required for married person."));
        addItem(new DummyItem("3", "Method Of Training",
                "1) The way of driving a practical vehicle is such that you can drive your car with confidence in day and night on any crowded road.\n\n2) Anyway, the complete information of your vehicle, such as the complete control and engine, is given in full details of the tire in the train maintenance pirad.\n\n3) The most important of all the legal deaths and the gestures of the hands of the Police. Pure knowledge is provided."));
        addItem(new DummyItem("4", "Training Terms and Conditions",
                "1) It is compulsory to have training with your license before two months of admission for training. Otherwise it can be canceled after signing. Will go After two months the license is to be withdrawn and then Rs 450 Fees it.\n\n2) Filled money will not be returned in any case.\n\n3 ) leave will be granted under government law. Suggestions\n\n4) Outstanding fees will be filled after 3 days. Training will not be stopped at the time of failure.\n\n5) There is no scope for wrongly getting licenses.\n\n6) After failure of examination, R.T.O Fees Rs 300 Fill it again.\n\n7) At school and in the outdoors, it will have to deal with courtesy.\n\n8) If the trainee is harmed by any kind of damage to the car, then he will have to compensate him.\n\n9) When there was any loss of time while driving, there was a mental harm (physical injury) for the person who was a Nintendateur proprietor and the driving school would not be responsible.\n\n10) It is mandatory to take the receipt when filling money, otherwise we will not be liable for it, and will not be valid without receipt.\n\n11) To make a license, the trainee will have the head office to come automatically."));
    }

    private static void addItem(DummyItem item) {
        ITEMS.add(item);
        ITEM_MAP.put(item.id, item);
    }

    private static DummyItem createDummyItem(int position) {
        return new DummyItem(String.valueOf(position), "Item " + position, makeDetails(position));
    }

    private static String makeDetails(int position) {
        StringBuilder builder = new StringBuilder();
        builder.append("Details about Item: ").append(position);
        for (int i = 0; i < position; i++) {
            builder.append("\nMore details information here.");
        }
        return builder.toString();
    }

    /**
     * A dummy item representing a piece of content.
     */
    public static class DummyItem {
        public final String id;
        public final String content;
        public final String details;

        public DummyItem(String id, String content, String details) {
            this.id = id;
            this.content = content;
            this.details = details;
        }


        @Override
        public String toString() {
            return content;
        }
    }
}
