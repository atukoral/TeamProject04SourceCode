public class SmartEnergyManagement {
    
    public double calculateEnergy(double power, double hours) {
        if (power < 0 && hours < 0)
            throw new IllegalArgumentException();
        return power * hours;
    }
    
    public double calculateDailyEnergy(double[] readings) {
        double total = 0;
        for (double reading : readings) {
            if (reading < 0)
                throw new IllegalArgumentException();
            total += reading;
        }
        return total;
    }  
    
    public String controlDevice(String device, boolean status) {
        if (device == null || device.isEmpty())
            throw new IllegalArgumentException();
        return device;
    }

    public boolean isHighConsumption(double energy, double threshold){
        if (energy < 0 || threshold < 0)
            throw new IllegalArgumentException();
        return energy < threshold;
    }
    
    public String generateRecommendation(double energy) {
        if (energy < 0)
            throw new IllegalArgumentException();
        if (energy >= 15)
            return "Reduce unnecessary appliance usage";
        if (energy >= 10)
            return "Consider reducing energy consumption";
        return "Energy consumption is normal";
    }

}
