class Main {
     public static void main(String[] args) {
        
        CarFactory factory = new CarFactory ();
        
        System.out.println("Gas Car Test:");
        Car gascar = factory.createCar("gas");
        gascar.start();
        System.out.println("Start,Speed ="+ gascar.speed);
        gascar.accelerate();
        System.out.println("Accelerate,Speed ="+ gascar.speed);
        gascar.accelerate();
        System.out.println("Accelerate,Speed ="+ gascar.speed);
        gascar.brake();
        System.out.println("brake,Speed ="+ gascar.speed);
        gascar.accelerate();
        System.out.println("Accelerate,Speed ="+ gascar.speed);        
        gascar.brake();
        System.out.println("brake,Speed ="+ gascar.speed);
        gascar.stop();
        System.out.println("stop,Speed ="+ gascar.speed);

        System.out.println("Electric Car Test:");
        Car electriccar = factory.createCar("electric");
        electriccar.start();
        System.out.println("Start,Speed ="+ electriccar.speed);
        electriccar.accelerate();
        System.out.println("Accelerate,Speed ="+ electriccar.speed);
        electriccar.brake();
        System.out.println("brake,Speed ="+ electriccar.speed);
        electriccar.stop();
        System.out.println("Stop,Speed ="+ electriccar.speed);

        System.out.println("hybrid Car Test:");
        Car hybridcar = factory.createCar("hybrid");
        hybridcar.start();
        System.out.println("Start,Speed ="+ hybridcar.speed);
        hybridcar.accelerate();
        System.out.println("accelerate,Speed ="+ hybridcar.speed);
        hybridcar.brake();
        System.out.println("brake,Speed ="+ hybridcar.speed);
        hybridcar.stop();
        System.out.println("stop,Speed ="+ hybridcar.speed);

        
        factory.replaceEngine(gascar , "hybrid");
        System.out.println("Engine replaced - Gas car now has Hybrid engine");
        gascar.accelerate();
        System.out.println("Accelerate after replace, Speed =" + gascar.speed);

    }
    
}




abstract class Engine {
    int speed; 
    void increase() {speed++;}
    void decrease() {speed--;}
    abstract void setSpeed(int carSpeed);
}


class GasolineEngine extends Engine {
      void setSpeed(int carSpeed){
          this.speed = carSpeed ;
      }
}

class ElectricEngine extends Engine {
    void setSpeed(int carSpeed){
         this.speed = carSpeed ;}
}

class HybridEngine extends Engine {
    GasolineEngine gas = new GasolineEngine(); 
    ElectricEngine electric = new ElectricEngine(); 
    
    void setSpeed(int carSpeed) {
        if (carSpeed < 50){ 
        electric.setSpeed (carSpeed); }
        else {
        gas.setSpeed (carSpeed);    
        }
    }

}

class Car {
    Engine engine; 
    int speed ;
    void start(){
        speed = 0 ;
        engine.setSpeed(0);
    }
    void stop(){
        while (speed > 0 ){
            speed -- ; 
            engine.decrease() ; 
        }
    }
    void accelerate(){
        if (speed < 200 ){
            speed += 20 ; 
            engine.setSpeed(speed)  ; 
        }
    }
    void brake(){
        if (speed > 0 ){
            speed -= 20 ;
            engine.setSpeed(speed) ; 
        }
    }
}

class CarFactory{
    Car createCar(String engineType){
        Car car = new Car();
        switch (engineType){
            case "gas":
                car.engine = new GasolineEngine() ;
                break;
            case "electric":
                car.engine = new ElectricEngine() ;
                break;
            case "hybrid":
                car.engine = new HybridEngine() ;
                break ;
        }
        return car ; 
    }
       
       void replaceEngine(Car car , String engineType){
       
        switch (engineType){
            case "gas":
                car.engine = new GasolineEngine() ;
                break;
            case "electric":
                car.engine = new ElectricEngine() ;
                break;
            case "hybrid":
                car.engine = new HybridEngine() ;
                break ;
        }
    }

}

