// Mutable class
public class City {
    public String cityName;
    public String major;

    public City(String cityName, String major) {
        this.cityName = cityName;
        this.major = major;
    }

    public void setNewMajor(String newMajorName) {
        this.major = newMajorName;
    }

    public String getCityName() {
        return cityName;
    }

    public String getMajorName() {
        return major;
    }

    @Override
    public String toString() {
        return getCityName() + " (" + getMajorName() + ")";
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
