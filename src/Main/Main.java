package Main;
import util.DBconnection;
import dao.BusDAO;
import entity.Bus;
import java.sql.Connection;
import dao.PassengerDAO;
import entity.Passenger;
import java.util.*;



public class Main {
    static Scanner sc=new Scanner(System.in);
    static BusDAO dao=new BusDAO();
    static PassengerDAO pdao=new PassengerDAO();
    public static void main(String[] args) {


        while(true){
            int choice;
            System.out.println("1.view  all buses ");
            System.out.println("2. search buses");
            System.out.println("3. add bus");
            System.out.println("4. update fare");
            System.out.println("5.Delete bus");
            System.out.println("6. search bus by id");
            System.out.println("PASSENGER PORTION");
            System.out.println("7.view all passengers");
            System.out.println("8. Add Passenger");
            System.out.println("9. search passenger by id");
            System.out.println("10. Exit");
            System.out.println("enter your choice(1/2/3/4/5/6/7/8/9/10) :");
            choice= sc.nextInt();
            sc.nextLine();


            switch(choice){
                case 1:
                    viewBuses();
                    break;
                case 2:
                    searchBuses();
                    break;
                case 3:
                    addBus();
                    break;
                case 4:
                    updateFare();
                    break;
                case 5:
                    deleteBus();
                    break;
                case 6:
                    getBusbyId();
                    break;
                case 7:
                    viewAllPassengers();
                    break;
                case 8:
                    addPassenger();
                    break;
                case 9:
                    getPassengerById();;
                    break;
                case 10:
                    System.out.println("Thanks for using our service");
                    System.exit(0);
                default:
                    System.out.println("invalid choice");
            }
        }




    }
    public static void displayBuses(List<Bus> buses){

        if(buses.isEmpty()){
            System.out.println("No buses found");
            return;
        }

        for(Bus bus:buses){
            System.out.println(bus);
        }
    }
    public static void viewBuses(){

//        List<Bus> buses=dao.getAllBuses();
//       displayBuses(buses);
        displayBuses(dao.getAllBuses());
    }
    public static void searchBuses(){
        System.out.println("Enter source");
        String source=sc.nextLine();
        System.out.println("Enter Destination");
        String destination=sc.nextLine();

        List<Bus> buses = dao.searchBus(source,destination);
       displayBuses(buses);

    }


    public static void addBus(){
        System.out.println("Enter id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter bus name : ");
        String bus_name=sc.nextLine();
        System.out.println("Enter source");
        String source=sc.nextLine();
        System.out.println("Enter Destination");
        String destination=sc.nextLine();
        System.out.println("Enter available");
        int available_seats=sc.nextInt();
        System.out.println("Enter fare");
        double fare =sc.nextDouble();

//        dao.addBus(bus_name,source,destination,available_seats,fare);

        Bus bus=new Bus(id,bus_name,source,destination,available_seats,fare);
        dao.addBus(bus);
    }

    public static void updateFare(){
        System.out.println("Enter id of the bus");
        int id=sc.nextInt();
        System.out.println("Enter the new fare");
        double fare =sc.nextDouble();

        dao.updateFare(id,fare);

    }
    public static void deleteBus(){
        System.out.println("Enter id of the bus to be deleted");
        int id=sc.nextInt();

        dao.deleteBus(id);
    }
    public static void getBusbyId(){
        System.out.println("Enter id of the bus");
        int id=sc.nextInt();

        Bus  bus = dao.getBusById(id);
        System.out.println(bus);
    }

    public static void viewAllPassengers() {
        List<Passenger> p = pdao.viewPassengers();
        for (Passenger pa : p) {
            System.out.println(pa);
        }
    }
    public static  void addPassenger(){
//        System.out.println("Enter id of passenger : ");
//        int id=sc.nextInt();
//        sc.nextLine();
        System.out.println("Enter name of the passenger : ");
        String name=sc.nextLine();
        System.out.println("Enter age of passenger : ");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter phone number of the passenger : ");
        String phone=sc.nextLine();

        pdao.addPassenger(name,age,phone);

    }
    public static void getPassengerById()
    {
        System.out.println("Enter Passenger ID:");

        int id = sc.nextInt();

        Passenger passenger =pdao.getPassengerById(id);


        if(passenger != null)
        {
            System.out.println(passenger);
        }
        else
        {
            System.out.println("Passenger not found");
        }
    }



}
