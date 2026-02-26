class Cipla{
static String medicineName;
static String composition;
static String dosageForm;
static double price;
static int quantity;
static String manufacturer;
static String expiryDate;
static String prescriptionRequired;
static String storageCondition;
static double strength;

static boolean createMedicine(String name,String comp,String form, double pr,int qty,String manufact,String exp,String prescript,String storage, double str){

boolean isCreated=false;
boolean isNameValid=false;
boolean isCompValid=false;
boolean isFormValid=false;
boolean isPriceValid=false;
boolean isQtyValid=false;
boolean isManufactValid=false;
boolean isExpValid=false;
boolean isPrescriptionValid=false;
boolean isStorageValid=false;
boolean isStrengthValid=false;


if(name!=null&&!name.isEmpty()){
medicineName=name;
isNameValid=true;
System.out.println("Medicine name validated successfully..");
}else{
System.out.println("Name is required...");
}
if(comp!=null&&!comp.isEmpty()){
composition=comp;
isCompValid=true;
System.out.println("Composition validated successfully..");
}else{

System.out.println("Composition required..");
}
if(form!=null&&!form.isEmpty()){
dosageForm=form;
isFormValid=true;
System.out.println("Dosage form validated successfully..");

}else{
System.out.println("Dosage Form is required..");
}
if(pr>0){
price=pr;
isPriceValid=true;
System.out.println("Price validated successfully..");
}else{

System.out.println("Price is invalid..");
}
if(manufact!=null&&!manufact.isEmpty()){
manufacturer=manufact;
isManufactValid=true;
System.out.println("Manufacturer validated successfully..");

}else{

System.out.println("Manufacturer is required..");
}

if(qty>0){
quantity=qty;
isQtyValid=true;
System.out.println("Quantity validated successfully..");

}else{

System.out.println("Invalid quantity...");
}

if(exp!=null&&!exp.isEmpty()){

expiryDate=exp;
isExpValid=true;
System.out.println("Expiry date validated successfully..");

}else{

System.out.println("Expiry date required..");
}


if(prescript!=null&&prescript.isEmpty()){
prescriptionRequired=prescript;
isPrescriptionValid=true;
System.out.println("Prescript validated successfully..");

}else{
System.out.println("Prescription required...");
}

if (storage != null && !storage.isEmpty()) {
            storageCondition = storage;
            isStorageValid = true;
        } else {
            System.out.println("Storage Condition is required...");
        }

        if (str > 0) {
            strength = str;
            isStrengthValid = true;
        } else {
            System.out.println("Invalid Strength...");
        }

        if (isNameValid && isCompValid && isFormValid &&
            isPriceValid && isQtyValid && isManufactValid &&
            isExpValid && isStorageValid && isStrengthValid) {

            isCreated = true;
        }

        return isCreated;
    }

static void getMedicineDetails() {

        System.out.println("Medicine Details:");
        System.out.println("Name: " + medicineName);
        System.out.println("Composition: " + composition);
        System.out.println("Dosage Form: " + dosageForm);
        System.out.println("Price: ₹" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Prescription Required: " + prescriptionRequired);
        System.out.println("Storage: " + storageCondition);
        System.out.println("Strength: " + strength + " mg");
    }


}