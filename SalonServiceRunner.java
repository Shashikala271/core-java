class SalonServiceRunner {

    public static void main(String[] serv) {

        Salon salon = new Salon();

        salon.salonId = 1;
        salon.salonName = "Style Studio";
        salon.ownerName = "Anita";
        salon.location = "Bangalore";
        salon.contactNumber = "9876543210";
        salon.email = "stylestudio@gmail.com";
        salon.establishedYear = 2018;
        salon.totalEmployees = 12;
        salon.openingTime = "9 AM";
        salon.closingTime = "9 PM";
        salon.hairCutAvailable = true;
        salon.facialAvailable = true;
        salon.spaAvailable = true;
        salon.makeupService = true;
        salon.onlineBooking = true;
        salon.salonType = "Unisex";
        salon.averageServicePrice = 500;
        salon.totalChairs = 8;
        salon.managerName = "Ravi";
        salon.salonStatus = "Open";

       

        Service service = new Service();
        salon.service=service;
        service.serviceId = 101;
        service.serviceName = "Hair Cut";
        service.serviceCategory = "Hair Styling";
        service.durationMinutes = 30;
        service.price = 300;
        service.stylistName = "Rahul";
        service.equipmentUsed = "Scissors & Trimmer";
        service.appointmentRequired = false;
        service.homeServiceAvailable = false;
        service.premiumService = false;
        service.unisexService = true;
        service.serviceDescription = "Basic hair cutting service";
        service.hairTypeSuitable = "All Hair Types";
        service.skinTypeSuitable = "Not Applicable";
        service.popularityRank = 1;
        service.totalCustomersPerDay = 25;
        service.serviceTiming = "10 AM - 8 PM";
        service.serviceRoom = "Room 2";
        service.serviceManager = "Kiran";
        service.serviceStatus = "Available";

         salon.getSalonDetails();

    }
}