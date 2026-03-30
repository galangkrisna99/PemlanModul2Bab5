package bab_53;

public class Vehicle1 {
    private double load;
    private final double maxLoad = 10000; 

   
    public Vehicle1() {
        this.load = 0.0D; 
    }

    public double getLoad() {
        return this.load;
    }

    public double getMaxLoad() {
        return this.maxLoad;
    }

    public boolean addBox(double weight) {
        double temp = 0.0D;
        temp = this.load + weight;
        
        if (temp <= this.maxLoad) {
            this.load = this.load + weight;
            return true; 
        } else {
            return false;
        }
    }
}