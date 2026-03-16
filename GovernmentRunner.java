class GovernmentRunner {

    public static void main(String[] govt) {

        Policy policy = new Policy(
        101,
        "Digital India",
        "Technology Policy",
        "IT Ministry",
        "01-Jul-2015",
        "Citizens",
        1000000000,
        10,
        true,
        false,
        true,
        "Ashwini Vaishnaw",
        "Improve digital infrastructure",
        "NIC",
        50000000,
        5,
        "Development",
        "High Impact",
        "India",
        "Active"
        );

        Government government = new Government(
        1,
        "Government of India",
        "President",
        "New Delhi",
        "India",
        1947,
        50,
        1000000,
        500000000000.0,
        "Narendra Modi",
        true,
        true,
        true,
        true,
        "www.india.gov.in",
        "info@india.gov.in",
        1400000000,
        5,
        "Democratic",
        "Active",
        policy
        );

        government.getGovernmentDetails();
    }
}