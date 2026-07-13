public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;
    private String phoneNumber;

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        //TODO : finish it with parameter validation


        this.id = (id > 0) ? id : -1;
        this.name = name;
        if (birthYear >= 1900 && birthYear <= 2026)
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; // your default value

        if (height >= 140 && height <= 270) {
            this.height = height;
        } else {
            this.height = -1;
        }

        if (weight >= 20 && weight <= 200) {
            this.weight = weight;
        } else {
            this.weight = -1;
        }
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }
    ////// Getters /////////
    public int getId() {return this.id;}
    // TODO : add all getters

    public String getName() {return this.name;}

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {return height;}

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {return this.bloodGroup;}

    public String getPhoneNumber() {return this.phoneNumber;}

    //// calculating BMI
    public double getBMI() {
        if (this.height <= 0) { return 0.0;}
        double heightInMeters = this.height / 100.0;
        return this.weight / (heightInMeters * heightInMeters);
    }
    //// calculating Age
    public int getAge(int currentYear){
        if(currentYear>=this.birthYear){
            return currentYear - this.birthYear;
        }else{
            return -1;
        }
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Blood Group : " + bloodGroup + "\n" +
                "Phone Number : " + phoneNumber;
    }


}
