package web.model;

public class Car {
    private String marka;
    private int year;
    private int model;

    Car(){

    }

    public Car(String marka, int year, int model) {
        this.marka = marka;
        this.year = year;
        this.model = model;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        this.model = model;
    }
}
