package javaAbstraction;

/**
 * Problem 10: Smart Appliance Energy Report
 *
 * Use an abstract appliance type to operate different devices
 * and calculate their energy usage through common references.
 *
 * Author : Hemang
 * Date : 03-10-2026
 */
public class SmartApplianceEnergyReport {

    // Shared device data and energy calculation belong in the abstract class.
    static abstract class SmartAppliance {
        private final String applianceName;
        private final double powerWatts;

        SmartAppliance(String applianceName, double powerWatts) {
            this.applianceName = applianceName;
            this.powerWatts = powerWatts;
        }

        public String getApplianceName() {
            return applianceName;
        }

        public double calculateEnergyUsage(int hours) {
            return powerWatts * hours / 1000;
        }

        public abstract void operate();
    }

    static class SmartLight extends SmartAppliance {
        SmartLight(String applianceName, double powerWatts) {
            super(applianceName, powerWatts);
        }

        @Override
        public void operate() {
            System.out.println(getApplianceName() + " is lighting the room.");
        }
    }

    static class SmartFan extends SmartAppliance {
        SmartFan(String applianceName, double powerWatts) {
            super(applianceName, powerWatts);
        }

        @Override
        public void operate() {
            System.out.println(getApplianceName() + " is circulating air.");
        }
    }

    static class SmartHeater extends SmartAppliance {
        SmartHeater(String applianceName, double powerWatts) {
            super(applianceName, powerWatts);
        }

        @Override
        public void operate() {
            System.out.println(getApplianceName() + " is warming the room.");
        }
    }

    public static void main(String[] args) {
        int hoursUsed = 3;

        // Each concrete appliance supplies its own operation.
        SmartAppliance[] appliances = {
                new SmartLight("Desk Light", 12),
                new SmartFan("Bedroom Fan", 60),
                new SmartHeater("Room Heater", 1500)
        };

        // The shared report works with every appliance type.
        for (SmartAppliance appliance : appliances) {
            appliance.operate();
            System.out.println("Energy for " + hoursUsed + " hours: "
                    + appliance.calculateEnergyUsage(hoursUsed) + " kWh");
        }
    }
}
