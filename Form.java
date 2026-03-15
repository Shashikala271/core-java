class Form {

    int formId;
    String formName;
    String formType;
    String applicantName;
    String applicantAddress;
    String applicantEmail;
    String contactNumber;
    int applicantAge;
    String gender;
    String qualification;
    String submissionDate;
    String approvalStatus;
    boolean isVerified;
    boolean isApproved;
    boolean isSubmitted;
    String departmentName;
    String formPurpose;
    double processingFee;
    String officerName;
    String remarks;

    public void getFormDetails(){

        System.out.println("-------");
        System.out.println("The Form details : ");
        System.out.println("The formName : "+this.formName);
        System.out.println("The formType : "+this.formType);
        System.out.println("The applicantName : "+this.applicantName);
        System.out.println("The applicantAddress : "+this.applicantAddress);
        System.out.println("The applicantEmail : "+this.applicantEmail);
        System.out.println("The contactNumber : "+this.contactNumber);
        System.out.println("The applicantAge : "+this.applicantAge);
        System.out.println("The gender : "+this.gender);
        System.out.println("The qualification : "+this.qualification);
        System.out.println("The submissionDate : "+this.submissionDate);
        System.out.println("The approvalStatus : "+this.approvalStatus);
        System.out.println("The isVerified : "+this.isVerified);
        System.out.println("The isApproved : "+this.isApproved);
        System.out.println("The isSubmitted : "+this.isSubmitted);
        System.out.println("The departmentName : "+this.departmentName);
        System.out.println("The formPurpose : "+this.formPurpose);
        System.out.println("The processingFee : "+this.processingFee);
        System.out.println("The officerName : "+this.officerName);
        System.out.println("The remarks : "+this.remarks);
    }
}