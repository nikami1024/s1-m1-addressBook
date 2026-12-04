public final class Building {
    private final String address;
    private final City city;
    private final String state;
    private final int postcode;
    private final String country;

    public Building(String address, City city, String state, int postcode, String country) {
        this.address = address;
        this.city = new City(city.getCityName(), city.getMajorName());
        this.state = state;
        this.postcode = postcode;
        this.country = country;
    }

    public String getFullAddress() {
        return address +", " + city.toString() + ", " + state + ", " + postcode + ", " + country;
    }

    public City getCityObject() {
        return city;
    }

    @Override
    public String toString() {
        return super.toString();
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
