
package com.kodewala.oops.rev1;

class Delivery {

    public void doDelivery() {
        System.out.println("Delivery.doDelivery");
    }
}

class ExpressBee extends Delivery {

    @Override
    public void doDelivery() {
        System.out.println("ExpressBeeDelivery...");
    }
}

class Fkart extends ExpressBee {

    @Override
    public void doDelivery() {
        System.out.println("FkartDelivery");
    }
}

public class Driver {

    public static void main(String[] args) {

        Delivery delivery = new Delivery();
        //compile time --> it will check the method in delivery class
        // runTime --> it will call the method of delivery class 
        delivery.doDelivery();

        delivery.hashCode();
//        parent class can reffer child objects
        Delivery delivery1 = new ExpressBee();
        delivery1.doDelivery();

        Delivery delivery2 = new Fkart();
        delivery2.doDelivery();
        
        /*
         * let child calling the parent class
         * technically it is not possible to downcast the parent class object here we only resolve the compilation problem
         * but during run time it throws ClasCastException
         * */
        
        
        Delivery del = new ExpressBee();
        ExpressBee expressBees = (ExpressBee) del;
        expressBees.doDelivery();
    }
}
