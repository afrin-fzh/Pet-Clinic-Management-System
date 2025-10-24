//importing required library/modules
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class PetManagementSystem {

    //start of main method
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        PetArrayList pets = new PetArrayList();
        pets.getData(); //loading previous data from ClinicsDetails.txt and PetDetails.txt


        //menu system for operations
        System.out.println("Welcome to the Pet Management System!");
        boolean done = true;
        while (done) {
            System.out.println("1. Add a new pet");
            System.out.println("2. Delete a pet");
            System.out.println("3. Modify a pet");
            System.out.println("4. Make a pet speak");
            System.out.println("5. Display all pets");
            System.out.println("6. Search for pet using name or colour");
            System.out.println("7. Create clinic report");
            System.out.println("8. Exit");
            System.out.println("Enter your choice: ");
            int option = -1;
            if (myScanner.hasNextInt()) {
                option = myScanner.nextInt();
                if (option >= 1 && option <= 8) {
                    System.out.println("You selected " + option);
                } else {
                    System.out.println("Please enter a number between 1 and 8!");
                }
            } else {
                System.out.println("Please enter a number!");
                myScanner.next();
            }


            //switch cases for each option
            switch (option) {
                case 1:
                    System.out.println("Type (Dog or Cat): ");
                    String type = myScanner.next();

                    System.out.println("Name: ");
                    String name = myScanner.next();

                    System.out.println("Age: ");
                    double age = myScanner.nextDouble();

                    System.out.println("Colour: ");
                    String colour = myScanner.next();

                    System.out.println("Weight (kg): ");
                    double weight = myScanner.nextDouble();

                    System.out.println("Breed: ");
                    String breed = myScanner.next();

                    if(type== null || colour==null|| breed== null || type.isEmpty() || name.isEmpty() || colour.isEmpty() || breed.isEmpty() || age<=0 || weight <= 0){
                        System.out.println("Invalid/incomplete data will not be saved");
                        break;
                    }

                    try {
                        if (type.equalsIgnoreCase("Dog")) {
                            pets.addPet(new Dog(name, age, colour, weight, breed));
                        } else if (type.equalsIgnoreCase("Cat")) {
                            pets.addPet(new Cat(name, age, colour, weight, breed));
                        } else {
                            System.out.println("Invalid type. Enter 'Cat' or 'Dog': ");
                        }
                    } catch (IllegalArgumentException error) {
                        System.out.println("Error");
                    }
                    break;

                case 2:
                    System.out.println("Enter name of pet to delete: ");
                    String answer = myScanner.next();
                    pets.deletePet(answer);
                    break;

                case 3:
                    pets.modifyPet(myScanner);
                    break;

                case 4:
                    if (pets.pets.isEmpty()){
                        System.out.println("No pets found");
                    }else{
                        pets.displayPets();
                        System.out.println("Choose a pet to speak");
                    }
                    System.out.println("Enter number: ");
                    int number = myScanner.nextInt();

                    if (number >= 1 && number <= pets.pets.size()){
                        System.out.println(pets.pets.get(number-1).speak());
                    }else{
                        System.out.println("Invalid number");
                    }
                    break;


                case 5:
                    pets.displayPets();
                    break;

                case 6:
                    System.out.println("Enter name or colour of pet to search: ");
                    myScanner.nextLine();
                    String searchAnswer = myScanner.nextLine();
                    pets.searchPet(searchAnswer);
                    break;

                case 7:
                    pets.createReport();
                    break;

                case 8:
                    String clinicReport= pets.createReport();
                    pets.saveData(clinicReport);
                    done = false;
                    System.out.println("Thank you for using Pet Management System!");
                    break;

                default:
                    System.out.println("Invalid option");



            }//end of switch cases

        }//end of while loop

    }//end of main method

    //pets arraylist to store pet data
    public static class PetArrayList{
        ArrayList<Pet> pets;
        public PetArrayList(){
            pets = new ArrayList<>();
        }

        //methods
        public void addPet(Pet pet){
            pets.add(pet);
            System.out.println("Pet added successfully");
        }
        public void deletePet(String answer){
            boolean found = false;
            for(int i = 0; i<pets.size(); i++){
                Pet pet = pets.get(i);
                if (pet.name.equalsIgnoreCase(answer)){
                    pets.remove(i);
                    found = true;
                    i--;
                }
            }
            if(!found){
                System.out.println("Pet not found");
            }else{
                System.out.println("Pet deleted successfully");
            }

        }

        public void modifyPet(Scanner myScanner) {
            if (pets.isEmpty()) {
                System.out.println("No pets found");
                return;
            }
            displayPets();
            System.out.println("Choose a pet number to modify: ");
            int choice = myScanner.nextInt();

            if (choice < 1 || choice > pets.size()) {
                System.out.println("Invalid choice");
                return;
            }
            Pet modifyingPet = pets.get(choice - 1);
            System.out.println("Enter new name:");
            modifyingPet.name = myScanner.next();

            System.out.println("Enter new age:");
            modifyingPet.age = myScanner.nextInt();

            System.out.println("Enter new colour:");
            modifyingPet.colour = myScanner.next();

            System.out.println("Enter new weight:");
            modifyingPet.weight = myScanner.nextDouble();

            if (modifyingPet instanceof Cat){
                Cat cat = (Cat) modifyingPet;
                System.out.println("Enter new breed:");
                cat.breed = myScanner.next();
            }else if (modifyingPet instanceof Dog){
                Dog dog = (Dog) modifyingPet;
                System.out.println("Enter new breed:");
                dog.breed = myScanner.next();
            }
            System.out.println("Pet modified successfully");
        }

        public void displayPets(){
            if (pets.isEmpty()){
                System.out.println("No pets found");
            }else{
                for (int i = 0; i <pets.size(); i++){
                    System.out.print((i+1) + ". ");
                    System.out.println("Name: " + pets.get(i).name + " Age: " + pets.get(i).age + " Colour: " + pets.get(i).colour + " Weight: " + pets.get(i).weight + "kg");
                    if (pets.get(i) instanceof Cat){
                        System.out.print("Breed: "+ ((Cat) pets.get(i)).breed);
                        System.out.println(" Type: Cat");
                    }else if(pets.get(i) instanceof Dog){
                        System.out.print("Breed: "+ ((Dog) pets.get(i)).breed);
                        System.out.println(" Type: Dog");
                    }

                }
            }
        }
        public void searchPet(String searchAnswer){
            boolean found = false;
            for(int i = 0; i<pets.size(); i++){
                Pet pet = pets.get(i);
                if (pet.name.equalsIgnoreCase(searchAnswer)||pet.colour.equalsIgnoreCase(searchAnswer)){
                    System.out.println("Name: " + pets.get(i).name + " Age: " + pets.get(i).age + " Colour: " + pets.get(i).colour + " Weight: " + pets.get(i).weight + "kg");
                    if (pets.get(i) instanceof Cat){
                        System.out.print("Breed: "+ ((Cat) pets.get(i)).breed);
                        System.out.println(" Type: Cat");
                    }else if(pets.get(i) instanceof Dog){
                        System.out.print("Breed: "+ ((Dog) pets.get(i)).breed);
                        System.out.println(" Type: Dog");
                    }
                    System.out.println(pet.speak());
                    found = true;
                }
            }
            if (!found){
                System.out.println("Pet not found");
            }

        }
        public String createReport(){
            String clinicName = "Belfast Pet Clinic";
            System.out.println(clinicName);

            int totalPets = pets.size();
            int totalCats=0, totalDogs = 0;
            String dominantColour = " ";
            int colourCounter = 0;

            for (int i = 0; i < totalPets; i++){
                Pet selectedPet=pets.get(i);

                if (selectedPet instanceof Cat){
                    totalCats++;
                }else if (selectedPet instanceof Dog){
                    totalDogs++;
                }
                int dominantColourCounter = 0;
                for (int j = 0; j < totalPets; j++){
                    if (selectedPet.colour.equalsIgnoreCase(pets.get(j).colour))
                        dominantColourCounter++;
                }
                if (dominantColourCounter > colourCounter){
                    colourCounter = dominantColourCounter;
                    dominantColour = selectedPet.colour;
                }

            }
            String clinicReport = "Total cats: "+ totalCats + "\n"+ "Total dogs: "+ totalDogs + "\n"+ "Dominant colour: " +dominantColour;
            System.out.println(clinicReport);
            return clinicReport;

        }
        public void saveData(String clinicReport){

            try{
                FileWriter cw = new FileWriter("ClinicsDetails.txt");  //cw => clinicWriter
                cw.write("Clinic Report: " + clinicReport +"\n");
                cw.close();

                FileWriter pw = new FileWriter("PetDetails.txt");  //pw => petWriter
                for (int i = 0; i < pets.size(); i++){
                    if (pets.get(i) != null && !pets.get(i).name.isEmpty() && pets.get(i).age >0 && !pets.get(i).colour.isEmpty() && pets.get(i).weight > 0){
                        pw.write(pets.get(i).name + ","+ pets.get(i).age + ","+ pets.get(i).colour + ","+ pets.get(i).weight + ",");
                        if (pets.get(i) instanceof Cat){
                            pw.write("Cat,"+((Cat) pets.get(i)).breed +"\n");
                        }else if (pets.get(i) instanceof Dog){
                            pw.write("Dog,"+ ((Dog) pets.get(i)).breed+"\n");
                        }
                    }
                }
                pw.close();
                System.out.println("Saved successfully");

            }catch(IOException e){
                System.out.println(e);
            }
        }
        public void getData(){
            try{
                BufferedReader cr = new BufferedReader(new FileReader("ClinicsDetails.txt"));  //cr => clinicReader
                String clinicNameLine = cr.readLine();
                if (clinicNameLine != null && !clinicNameLine.contains(":")) {
                    String[] clinicNameParts = clinicNameLine.split(":");
                    if (clinicNameParts.length > 1) {
                        String clinicName = clinicNameParts[1].trim();
                        System.out.println("Clinic Name: " + clinicName);

                    } else {
                        System.out.println("Clinic Name not found");
                    }
                    cr.close();
                }


                BufferedReader pr= new BufferedReader(new FileReader("PetDetails.txt")); //pr => petReader
                String line;
                while ((line= pr.readLine())!=null){
                    String [] data = line.split(",");
                    String name = data[0];
                    double age = Double.parseDouble(data[1]);
                    String colour = data[2];
                    double weight = Double.parseDouble(data[3]);
                    String type = data[4];
                    String breed = data[5];
                    if (type.equalsIgnoreCase("Dog")) {
                        pets.add(new Dog(name, age, colour, weight, breed));
                    } else if (type.equalsIgnoreCase("Cat")) {
                        pets.add(new Cat(name, age, colour, weight, breed));
                    }

                }pr.close();
                System.out.println("Data arranged successfully");

            }catch(IOException e){
                System.out.println(e);
            }
        }



    }//end of PetArrayList class
}//end of PetManagementSystem class




//Pet as base class
abstract class Pet{
    String name;
    double age;
    String colour;
    double weight;
    public Pet(String name, double age, String colour, double weight) {
        this.name = name;
        this.age = age;
        this.colour = colour;
        this.weight = weight;
        if (name.isEmpty() || age <=0 || colour.isEmpty() || weight<=0){
            throw new IllegalArgumentException("No input, data will not be saved");}
    }
    abstract String speak();
}

//Dog as subclass
class Dog extends Pet{
    String breed;
    public Dog(String name, double age, String colour, double weight, String breed) {
        super(name, age, colour, weight);
        this.breed = breed;
    }
    @Override
    String speak() {
        return "Woof! I am " + name + " , a " +age+ " year old " + breed + " dog.";
    }
}

//Cat as subclass
class Cat extends Pet{
    String breed;
    public Cat(String name, double age, String colour, double weight, String breed) {
        super(name, age, colour, weight);
        this.breed = breed;

    }
    @Override
    String speak(){
        return "Miaow! I am " + name + " , a "+ age +" year old " + breed + " cat.";
    }
}






