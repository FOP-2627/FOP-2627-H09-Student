package h09;

public class Main {

    public static void main(String[] args) {
        // Remove the following line to uncomment the block of code below
        /*
        System.out.println("Test 1: Gültige Wasserprobe:");
        WaterSample sample = new WaterSample(7.0, 20.0, 18.5);
        System.out.println("pH-Wert: " + sample.getPhValue());
        System.out.println("Verschmutzung: " + sample.getPollution());
        System.out.println("Temperatur: " + sample.getTemperature() + "\n");

        System.out.println("Test 2: Defekter Sensor:");
        try {
            WaterSample.createWaterSample(new Sensor(-1000));
        } catch (h09.exceptions.InvalidSensorValueException exception) {
            System.out.println(exception.getMessage() + "\n");
        }

        System.out.println("Test 3: TreatmentPlant vorbereiten:");
        ControlCenter controlCenter = new ControlCenter(3);

        Basin emptyBasin = new Basin("Empty Basin", 100.0, 0.0);
        Basin normalBasin = new Basin("Normal Basin", 100.0, 50.0);
        Basin fullBasin = new Basin("Full Basin", 100.0, 100.0);

        controlCenter.addBasin(emptyBasin);
        controlCenter.addBasin(normalBasin);
        controlCenter.addBasin(fullBasin);

        System.out.println("Becken wurden erfolgreich hinzugefügt. \n");

        System.out.println("Test 4: Pumpen aus leerem Becken");
        controlCenter.safeTransfer("Empty Basin", "Normal Basin", 10.0);
        System.out.println();

        System.out.println("Test 5: Pumpen in volles Becken");
        controlCenter.safeTransfer("Normal Basin", "Full Basin", 10.0);
        System.out.println();

        System.out.println("Test 6: Nicht vorhandenes Becken");
        controlCenter.safeTransfer("Unknown Basin", "Normal Basin", 10.0);
        System.out.println();

        System.out.println("Test 7: Ausgabe des Incident-Logs");
        controlCenter.getIncidentLog().printIncidentLog();
        /**/
    }
}
