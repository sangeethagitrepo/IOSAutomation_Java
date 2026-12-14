package Config;

import java.util.*;

public class HomeScreenConfig {

    public record CityHomeConfig(
            List<String> tiles,
            List<String> sections,
            Runnable extraChecks
    ) {}

    private static final Map<String, CityHomeConfig> CONFIG = new HashMap<>();

    static {
        // ===== UAE — each city has its own independent entry =====
        // (today they're identical; if any city diverges later, edit just that one)

        CONFIG.put("Dubai", new CityHomeConfig(
                Arrays.asList("Personal","Monthly", "Daily - Weekly", "Elite & Exotic","Back to School", "Airport", "JETOUR"),
                Arrays.asList("Flexible Monthly Rentals", "Back-to-School: Flat Rate Offer",
                        "2027 Jetour Exclusive launch", "Summer Sale: AED 50 Off - SUMSD", "Audi & VW Exclusive","Premium Exotic Cars",
                        "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Arrive & Drive", "Brand Partnership"),
                null
        ));

        CONFIG.put("Abu Dhabi", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "Airport"),
                Arrays.asList("Flexible Monthly Rentals", "Back-to-School: Flat Rate Offer","Summer Sale: AED 50 Off - SUMSD", "Audi & VW Exclusive", "Premium Exotic Cars","Brand Exclusive", "Chauffeur Service by","Showrooms", "Arrive & Drive", "Brand Partnership"),
                null
        ));

        CONFIG.put("Sharjah", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "Airport"),
                Arrays.asList("Flexible Monthly Rentals", "Back-to-School: Flat Rate Offer", "Summer Sale: AED 50 Off - SUMSD", "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Arrive & Drive", "Brand Partnership"),
                null
        ));

        CONFIG.put("Ras Al-Khaimah", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "Airport"),
                Arrays.asList("Flexible Monthly Rentals","Summer Sale: AED 50 Off - SUMSD" , "Premium Exotic Cars", "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Arrive & Drive", "Brand Partnership"),
                null
        ));

        CONFIG.put("Al Ain", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "Airport"),
                Arrays.asList("Flexible Monthly Rentals", "Back-to-School: Flat Rate Offer", "Summer Sale: AED 50 Off - SUMSD","Audi & VW Exclusive", "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Arrive & Drive"),
                null
        ));

        CONFIG.put("Fujairah", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "Airport"),
                Arrays.asList("Flexible Monthly Rentals","Summer Sale: AED 50 Off - SUMSD" , "Premium Exotic Cars", "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Arrive & Drive"),
                null
        ));

        CONFIG.put("Ajman", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly", "Elite & Exotic", "Back to School", "JETOUR"),
                Arrays.asList("Flexible Monthly Rentals","Summer Sale: AED 50 Off - SUMSD" , "Premium Exotic Cars", "Brand Exclusive", "Chauffeur Service by", "Showrooms", "Brand Partnership"),
                null
        ));

        // ===== KSA — TODO, fill from real app =====
        CONFIG.put("Jeddah", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Riyadh", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        // ... Makkah, Madinah, Abha, Dammam, Alkhobar — same pattern, fill TODOs

        // ===== Oman — TODO =====
        CONFIG.put("Muscat", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Salalah", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Sohar", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));

        // ===== Bahrain — TODO =====
        CONFIG.put("Manama", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Seef", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Riffa", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));

        // ===== Qatar, UK, Kuwait — TODO =====
        CONFIG.put("Doha", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("London", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
        CONFIG.put("Kuwait", new CityHomeConfig(
                Arrays.asList("Personal", "Monthly", "Daily - Weekly" /* TODO */),
                Arrays.asList(/* TODO */),
                null
        ));
    }

    public static CityHomeConfig get(String city) {
        CityHomeConfig cfg = CONFIG.get(city);
        if (cfg == null) {
            throw new RuntimeException(
                    "No home screen config defined for city: '" + city + "'");
        }
        return cfg;
    }

    public static boolean hasConfig(String city) {
        return CONFIG.containsKey(city);
    }
}