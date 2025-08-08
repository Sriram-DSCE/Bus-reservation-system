import java.util.*;
class bus {
    int busno;
    boolean ac;
    int capacity;
    String route;
    String timing;
    int amt;
    bus(int no, boolean ac, int capacity,String rute,String time,int amt) {
        this.busno = no;
        this.ac = ac;
        this.capacity = capacity;
        this.route=rute;
        this.timing=time;
        this.amt=amt;
    }
    public int getcapacity() {
        return capacity;
    }
    public void setcapacity(int cap) {
        capacity = cap;
    }
    public boolean setac() {
        return ac;
    }
    public void setac(int a) {
        this.ac = ac;
    }
    public int getbusno() {
        return busno;
    }
    
    public void displaybusinfo(){
        System.out.println("Bus no:" + busno +" |"+" AC:" + ac +" |"+" Capacity:" + capacity+" |"+" Route:"+route+" |"+" Timing:"+timing+" |"+" Amount:"+amt+"rs");
    }
}
class booking {
     String passengername;
     int busno;
     int payment;
     booking() {
          Scanner sc = new Scanner(System.in);
          System.out.println("Enter the pasanger name:");
          passengername = sc.next();
          System.out.println("Enter the bus no:");
          busno = sc.nextInt();
          System.out.println("Payment:");
          payment=sc.nextInt();
     }
     public boolean isavalable(ArrayList<bus> buses, ArrayList<booking> bookings) {
          int capacity = 0;
          for (bus b : buses) {
               if (b.getbusno() == busno)
                    capacity = b.getcapacity();
          }
          int booked = 0;
          for (booking bo : bookings) {
               if (bo.busno == busno) {
                    booked++;
               }
          }
          return booked < capacity ? true : false;
     }
     static String seat() {
          Scanner sc = new Scanner(System.in);
          System.out.println("window, middle , corner");
          String seat = sc.next();
          if (seat.equals("window")||seat.equals("middle")||seat.equals("corner")) {
               return seat;
          }
          else{
               return "Invalid";
          }
     }
}
public class busdemo {
    public static void main(String[] args) {
        ArrayList<bus> buses =new ArrayList<bus>();
        ArrayList<booking> bookings=new ArrayList<booking>();
        buses.add(new bus(1,true,40,"chennai to bangalore","11.45AM",560));
        buses.add(new bus(2,false,50,"Chennai to karur","12.00PM",440));
        buses.add(new bus(3,true,60,"chennai to ariyalur","1.00PM",560));
        int useropt=1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Sundhra Bus Travels......");
        System.out.println("___________________________________________________________________________________");
        

        while (useropt == 1) {
            System.out.println("Booking: Enter 1");
            System.out.println("Exit: Enter 2");
            useropt = sc.nextInt();
            if (useropt == 1) {
                System.out.println("booking........");
                for (bus b:buses){
                    b.displaybusinfo();
                    System.out.println("_________________________________________________________________________");
        }
                booking Booking=new booking();
                if(Booking.isavalable(buses,bookings)) {
                    bookings.add(Booking);
                    System.out.println(booking.seat());
                    System.out.println("your booking is confirmed");
                }
                    else{
                        System.out.println("seat are full please try another bus");
                    }
                }
            }
        }
    }