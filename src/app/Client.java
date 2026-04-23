package app;

public class Client {
    public void run() {
        TransportFactory carFactory = new CarFactory();
        TransportFactory planeFactory = new PlaneFactory();

        Transport car = carFactory.createTransport();
        Transport plane = planeFactory.createTransport();

        System.out.println("Car belongs  " + car.getClass());
        System.out.println("Plane belongs  " + plane.getClass());
        car.move();
        plane.move();
    }
}
