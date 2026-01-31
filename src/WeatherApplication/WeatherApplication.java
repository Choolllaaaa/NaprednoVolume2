package WeatherApplication;

import java.util.*;

interface Subject{
    public void notifyAObservers();
    public void remove(Observer observer);
    public void register(Observer observer);
}

interface Observer{
    public void update(float temperature, float humidity, float pressure);
}

class WeatherDispatcher implements Subject{

    List<Observer> observers;

    float temperature = 0;
    float humidity = 0;
    float pressure = 0;

    public WeatherDispatcher(){
        observers = new ArrayList<>();
    }

    public float getTemperature() {
        return temperature;
    }

    public float getHumidity() {
        return humidity;
    }

    public float getPressure() {
        return pressure;
    }

    public void setMeasurements(float temperature, float humidity, float pressure){
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyAObservers();
    }

    @Override
    public void notifyAObservers(){
        for (Observer o : observers){
            o.update(this.temperature, this.humidity, this.pressure);
        }
        System.out.println();
    }

    @Override
    public void register(Observer observer) {
        if(!observers.contains(observer)){
            observers.add(observer);
        }

    }

    @Override
    public void remove(Observer observer) {
        observers.remove(observer);
    }
}

class CurrentConditionsDisplay implements Observer{

    WeatherDispatcher weatherDispatcher;

    public CurrentConditionsDisplay(WeatherDispatcher weatherDispatcher){
        this.weatherDispatcher = weatherDispatcher;
        weatherDispatcher.register(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("Temperature: " + temperature + "F");
        System.out.println("Humidity: " + humidity + "%");
    }
}

class ForecastDisplay implements Observer{

    WeatherDispatcher weatherDispatcher;
    float previousPressure = 0.0f;

    public ForecastDisplay(WeatherDispatcher weatherDispatcher){
        this.weatherDispatcher = weatherDispatcher;
        weatherDispatcher.register(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        if (pressure > previousPressure){
            System.out.println("Forecast: Improving");
        } else if (pressure == previousPressure){
            System.out.println("Forecast: Same");
        } else if (pressure < previousPressure){
            System.out.println("Forecast: Cooler");
        }
        previousPressure = pressure;
    }
}



public class WeatherApplication {

    public static void main(String[] args) {
        WeatherDispatcher weatherDispatcher = new WeatherDispatcher();

        CurrentConditionsDisplay currentConditions = new CurrentConditionsDisplay(weatherDispatcher);
        ForecastDisplay forecastDisplay = new ForecastDisplay(weatherDispatcher);

//        weatherDispatcher.register(currentConditions);
//        weatherDispatcher.register(forecastDisplay);

        Scanner scanner = new Scanner(System.in);
        while (scanner.hasNext()) {
            String line = scanner.nextLine();
            String[] parts = line.split("\\s+");
            weatherDispatcher.setMeasurements(Float.parseFloat(parts[0]), Float.parseFloat(parts[1]), Float.parseFloat(parts[2]));
            if(parts.length > 3) {
                int operation = Integer.parseInt(parts[3]);
                if(operation==1) {
                    weatherDispatcher.remove(forecastDisplay);
                }
                if(operation==2) {
                    weatherDispatcher.remove(currentConditions);
                }
                if(operation==3) {
                    weatherDispatcher.register(forecastDisplay);
                }
                if(operation==4) {
                    weatherDispatcher.register(currentConditions);
                }

            }
        }
    }
}