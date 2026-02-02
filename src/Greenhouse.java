public class Greenhouse {

    int numberOfFlowers;
    String name;
    boolean sprinklersOn;

    public Plant kimPlant, myPlant;


    public static void main(String[] args) {
        Greenhouse greenhouse = new Greenhouse();


    }

    public Greenhouse() {

        numberOfFlowers = 15;
        name = "Planting Parameters at the CSG";
        sprinklersOn = true;

        System.out.println("Welcome to " + name + "! It is " + sprinklersOn + " that we are watering plants right now. We have " + numberOfFlowers + " flowers!");
        randomReplant();
        veggieOfTheDay("carrot");
        countFlowers();
        changeTemperature();

        kimPlant = new Plant(3, "orange", true);
        kimPlant.printInfo();
        myPlant = new Plant(1, "green", true);
        myPlant.printInfo();


    }

    public void randomReplant() {
        int randomInt = 5;
        System.out.println("We are replanting " + randomInt + " vegetables today!");
    }

    public void veggieOfTheDay(String veggie) {

        System.out.println("Today's chosen veggie is: " + veggie);
    }

    public void countFlowers() {

        for (int x = 2; x <= 6; x++) {
            System.out.println(x);
        }

        for (int x = 20; x <= 110; x = x + 30) {
            System.out.println(x);
        }

        for (int x = 8; x >= 0; x--) {
            System.out.print(x + ", ");
        }

    }

    public void changeTemperature() {
        double randomNum = Math.random();

        if (randomNum < 0.25) {
            System.out.println("The temperature has decreased by 2 degrees.");

        }

        if (randomNum >= 0.25) {
            if (randomNum < 0.5) {
                System.out.println("The temperature has decreased by 1 degree.");
            }
        }

        if (randomNum >= 0.5) {
            if (randomNum < 0.75) {
                System.out.println("The temperature has increased by 1 degree.");
            }
        }

        if (randomNum >= 0.75) {
            System.out.println("The temperature has increased by 2 degrees");

        }


    }


}
