class DanceFormRunner {

    public static void main(String[] args) {

        Dance dance = new Dance();

        dance.danceId = 1;
        dance.danceName = "Bharatanatyam";
        dance.danceType = "Classical";
        dance.originCountry = "India";
        dance.musicType = "Carnatic";
        dance.numberOfPerformers = 5;
        dance.costumeType = "Traditional";
        dance.difficultyLevel = "High";
        dance.famousPerformer = "Rukmini Devi";
        dance.duration = 30;
        dance.rhythmStyle = "Adavus";
        dance.isClassical = true;
        dance.isFolk = false;
        dance.isPopular = true;
        dance.stageType = "Theatre";
        dance.trainingRequired = "Yes";
        dance.popularityRank = 1;
        dance.festivalPerformed = "Temple Festival";
        dance.mainInstrument = "Mridangam";
        dance.choreographerName = "Lakshmi";

        


        Form form = new Form();
        dance.form=form;
        form.formId = 101;
        form.formName = "Admission Form";
        form.formType = "Student";
        form.applicantName = "Rahul";
        form.applicantAddress = "Bangalore";
        form.applicantEmail = "rahul@gmail.com";
        form.contactNumber = "9876543210";
        form.applicantAge = 20;
        form.gender = "Male";
        form.qualification = "PUC";
        form.submissionDate = "10-03-2026";
        form.approvalStatus = "Pending";
        form.isVerified = false;
        form.isApproved = false;
        form.isSubmitted = true;
        form.departmentName = "Education";
        form.formPurpose = "College Admission";
        form.processingFee = 500;
        form.officerName = "Sharma";
        form.remarks = "Under Review";
        dance.getDanceDetails();
        
    }
}