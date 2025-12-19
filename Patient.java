public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private int phoneNumber;
    public Patient(int id,String name,int birthYear, double height,double weight,String bloodGroup,int phoneNumber){
        this.name = name;
        if(bloodGroup=="A"||bloodGroup=="B"||bloodGroup=="AB"||bloodGroup=="O") {
            if (birthYear > 0 || height > 0 || weight > 0) {
                this.id = id;
                this.birthYear = birthYear;
                this.height = height;
                this.weight = weight;
                this.bloodGroup = bloodGroup;
                this.phoneNumber = phoneNumber;

            } else {
                System.out.println("The given data of " + name + " is invalid");
            }
        }
        else{
            System.out.println("The given data of " + name + " is invalid");
        }
//        else {
//            this.birthYear= birthYear;
//        }
//        if(height<=0){
//            System.out.println("The given data is Invalid");

//        }
//        else{
//            this.height= height;
//        }
//        if(weight<=0){
//            System.out.println("The given data is Invalid");
//        }
//        else{
//            this.weight= weight;
//        }
//        this.name = name;
//        this.id = id;


    //Getter
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public int getBirthYear(){
        return this.birthYear;
    }
    public double getHeight() {
        return this.height;
    }
    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    //Getter

    //Method
    public int getAge(int currentYear){
        if(currentYear<=getBirthYear()){
            System.out.println("Invalid Year");
        }
        return currentYear-getBirthYear();
    }
    public void displayDetails(int currentYear) {
        if(bloodGroup=="A"||bloodGroup=="B"||bloodGroup=="AB"||bloodGroup=="O") {
            if (birthYear > 0 || height > 0 || weight > 0) {
                System.out.println("Patient Name: " + getName());
                System.out.println("Patient Age: " + getAge(currentYear));
                System.out.println("Patient Height (cm): " + getHeight());
                System.out.println("Patient Weight (kg): " + getWeight());
                System.out.println("Patient BMI: " + getBMI(getHeight(), getWeight()));
                System.out.println("Patient Phone Number: " + getPhoneNumber());
                System.out.println("Patient BloodType: " + getBloodGroup());

            } else {
                System.out.println("There is no data of " + getName());
            }
        }
        else{
            System.out.println("There is no data of " + getName());
        }
    }
    public double getBMI(double height, double weight){
        if(height<=0||weight<=0){
            return 0.0;
        }
        else {
            return weight/((height/100.0)*(height/100.0));
        }
    }
    //Method
}
